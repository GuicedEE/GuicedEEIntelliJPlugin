// SPDX-License-Identifier: Apache-2.0
package com.guicedee.intellij.wizard;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.zip.ZipOutputStream;
import java.util.zip.ZipEntry;

final class GradleWrapper {
    private static final List<String> FILES = List.of("gradlew", "gradlew.bat",
            "gradle/wrapper/gradle-wrapper.properties", "gradle/wrapper/gradle-wrapper.jar");

    private GradleWrapper() {}

    private static InputStream resource(String file) {
        String name = file.substring(file.lastIndexOf('/') + 1);
        return Objects.requireNonNull(GradleWrapper.class.getResourceAsStream("/gradle-starter/" + name));
    }

    static void write(Path root) throws IOException {
        for (String file : FILES) {
            Path destination = root.resolve(file);
            Files.createDirectories(destination.getParent());
            try (var source = resource(file)) {
                Files.copy(source, destination);
            }
            if (file.equals("gradlew")) destination.toFile().setExecutable(true);
        }
    }

    static void export(ZipOutputStream zip, String projectName) throws IOException {
        for (String file : FILES) {
            zip.putNextEntry(new ZipEntry(projectName + "/" + file));
            try (var source = resource(file)) {
                source.transferTo(zip);
            }
            zip.closeEntry();
        }
    }
}
