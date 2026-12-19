// SPDX-License-Identifier: Apache-2.0
package com.guicedee.intellij.wizard;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import java.nio.file.Files;
import java.util.*;
import static org.junit.Assert.*;

public class AppBuilderTest {
    @Rule public TemporaryFolder temp = new TemporaryFolder();

    private AppBuilder.Options options(String id, boolean gradle, boolean kotlin, String runtime,
                                       String deployment, List<String> modules) {
        return new AppBuilder.Options("org.example", id, "1.0", "org.example.demo", gradle, kotlin,
                false, runtime, deployment, true, true, true, true, modules);
    }

    @Test public void allPresetsGenerateWithBundledEngine() {
        assertEquals(18, AppBuilder.CATALOG.stacks().size());
        assertEquals(61, AppBuilder.CATALOG.modules().size());
        int i = 0;
        for (var stack : AppBuilder.CATALOG.stacks()) {
            assertTrue(stack.name(), AppBuilder.CATALOG.modules().containsAll(stack.modules()));
            boolean gradle = i % 2 == 1, kotlin = i % 4 >= 2;
            var target = AppBuilder.CATALOG.targets().get(i++ % 5);
            var files = AppBuilder.generate(options("my-app", gradle, kotlin, "jvm", target.id(), stack.modules()));
            assertTrue(files.containsKey(gradle ? "build.gradle.kts" : "pom.xml"));
            assertTrue(files.containsKey("src/main/" + (kotlin ? "kotlin" : "java")
                    + "/org/example/demo/Boot." + (kotlin ? "kt" : "java")));
            assertTrue(files.containsKey(".github/workflows/deploy.yml"));
            assertTrue(files.containsKey("apm.yml"));
            assertTrue(files.containsKey("MODULES.md"));
            assertTrue(files.containsKey("TEMPLATES.md"));
            assertTrue(files.get("src/main/java/module-info.java").contains("module my.app"));
        }
    }

    @Test public void snapshotArchiveMatchesPreview() throws Exception {
        var config = new AppBuilder.Options("org.example", "sample", "1.0", "org.example.demo",
                false, false, true, "jvm", "none", false, false, false, false, List.of("REST Services"));
        var files = AppBuilder.generate(config);
        assertTrue(files.get("pom.xml").contains("2.8.0-SNAPSHOT"));
        var path = temp.newFolder().toPath().resolve("sample.zip");
        AppBuilder.exportZip(path, config);
        try (var archive = new java.util.zip.ZipFile(path.toFile())) {
            assertEquals(files.size(), archive.size());
            for (var file : files.entrySet()) {
                var entry = archive.getEntry("sample/" + file.getKey());
                assertEquals(file.getValue(), new String(archive.getInputStream(entry).readAllBytes(),
                        java.nio.charset.StandardCharsets.UTF_8));
            }
        }
    }

    @Test public void gradleSnapshotArchiveIncludesRunnableWrapper() throws Exception {
        for (boolean kotlin : new boolean[] {false, true}) {
            var config = new AppBuilder.Options("org.example", "sample", "1.0", "org.example.demo",
                    true, kotlin, true, "jvm", "none", false, false, false, false, List.of("REST Services", "MongoDB"));
            var files = AppBuilder.generate(config);
            assertTrue(files.get("build.gradle.kts").contains("com.guicedee:bom:2.8.0-SNAPSHOT"));
            assertTrue(files.get("build.gradle.kts").contains("https://maven.guiced.net/snapshots/"));
            assertTrue(files.get("build.gradle.kts").contains("com.guicedee.services:mongodb-driver-reactivestreams"));
            var path = temp.newFolder().toPath().resolve("sample.zip");
            AppBuilder.exportZip(path, config);
            try (var archive = new java.util.zip.ZipFile(path.toFile())) {
                for (String name : List.of("gradlew", "gradlew.bat", "gradle/wrapper/gradle-wrapper.properties",
                        "gradle/wrapper/gradle-wrapper.jar")) {
                    assertNotNull(archive.getEntry("sample/" + name));
                }
            }
        }
    }

    @Test public void packagingAndClusterFiles() {
        var modules = AppBuilder.CATALOG.modules();
        var linked = AppBuilder.generate(options("demo", false, false, "jlink", "none", modules));
        assertTrue(linked.containsKey("app/pom.xml"));
        assertTrue(linked.containsKey("JLink/pom.xml"));
        assertTrue(linked.containsKey("CLUSTERING.md"));
        var nativeFiles = AppBuilder.generate(options("demo", true, true, "native", "none", modules));
        assertTrue(nativeFiles.containsKey("NativeBuild.java"));
        assertTrue(nativeFiles.containsKey("src/main/java/org/example/demo/NativeConfiguration.java"));
    }

    @Test public void rejectInvalidNamesAndConflictsBeforeWriting() throws Exception {
        assertThrows(IllegalArgumentException.class,
                () -> options("../escape", false, false, "jvm", "none", List.of()).validate());
        var root = temp.newFolder().toPath();
        var files = AppBuilder.generate(options("sample", false, false, "jvm", "none", List.of()));
        Files.writeString(root.resolve("pom.xml"), "keep");
        assertThrows(java.io.IOException.class, () -> AppBuilder.write(root, files));
        assertEquals("keep", Files.readString(root.resolve("pom.xml")));
        assertFalse(Files.exists(root.resolve("src")));
    }
}
