// SPDX-License-Identifier: Apache-2.0
package com.guicedee.intellij.wizard;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ScriptableObject;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.*;

final class AppBuilder {
    record Stack(String name, List<String> modules) {}
    record Target(String id, String name) {
        @Override public String toString() { return name; }
    }
    record Catalog(List<String> modules, List<Stack> stacks, List<Target> targets) {}
    record Options(String groupId, String artifactId, String version, String packageName,
                   boolean gradle, boolean kotlin, boolean snapshot, String runtimeTarget,
                   String deploymentTarget, boolean includeModuleTemplates, boolean includeAiTemplates,
                   boolean includeApmSkills, boolean includeWebAssemblySkill, List<String> selectedModules) {
        void validate() {
            if (!groupId.matches("[A-Za-z0-9_]+([.-][A-Za-z0-9_]+)*")
                    || !version.matches("[A-Za-z0-9][A-Za-z0-9._+-]*"))
                throw new IllegalArgumentException("Enter a valid group ID and version.");
            for (String name : List.of(packageName, artifactId.replace('-', '.'))) {
                if (!name.matches("[A-Za-z_][A-Za-z_0-9]*(\\.[A-Za-z_][A-Za-z_0-9]*)*")
                        || !javax.lang.model.SourceVersion.isName(name))
                    throw new IllegalArgumentException("Package and artifact ID must form valid Java names. Hyphens in artifact IDs become dots.");
            }
        }
    }
    private static final Gson JSON = new Gson();
    static final Catalog CATALOG = JSON.fromJson(resource("catalog.json"), Catalog.class);

    private static String resource(String name) {
        try (var stream = Objects.requireNonNull(AppBuilder.class.getResourceAsStream("/builder/" + name))) {
            return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    static Map<String,String> generate(Options options) {
        options.validate();
        try (var cx = Context.enter()) {
            cx.setLanguageVersion(Context.VERSION_ES6);
            cx.setInterpretedMode(true);
            var scope = cx.initSafeStandardObjects();
            scope.defineProperty("inputJson", JSON.toJson(options), ScriptableObject.READONLY);
            scope.defineFunctionProperties(new String[]{"atob"}, AppBuilder.class, ScriptableObject.READONLY);
            cx.evaluateString(scope, resource("generator.js"), "AppBuilder", 1, null);
            Object result = cx.evaluateString(scope, "JSON.stringify(generate(JSON.parse(inputJson)))", "generate", 1, null);
            return JSON.fromJson(result.toString(), new TypeToken<LinkedHashMap<String,String>>(){}.getType());
        }
    }

    public static String atob(String value) {
        return new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
    }

    static void exportZip(Path destination, Options options) throws IOException {
        var files = generate(options);
        try (var zip = new java.util.zip.ZipOutputStream(Files.newOutputStream(destination, StandardOpenOption.CREATE_NEW))) {
            for (var file : files.entrySet()) {
                zip.putNextEntry(new java.util.zip.ZipEntry(options.artifactId() + "/" + file.getKey()));
                zip.write(file.getValue().getBytes(StandardCharsets.UTF_8));
                zip.closeEntry();
            }
            if (options.gradle()) GradleWrapper.export(zip, options.artifactId());
        }
    }

    static void write(Path root, Map<String,String> files) throws IOException {
        root = root.toAbsolutePath().normalize();
        for (String name : files.keySet()) {
            Path file = root.resolve(name).normalize();
            if (!file.startsWith(root) || Files.exists(file))
                throw new IOException("Cannot create " + file);
            for (Path dir = file.getParent(); dir != null && dir.startsWith(root); dir = dir.getParent()) {
                if (Files.isSymbolicLink(dir) || Files.exists(dir) && !Files.isDirectory(dir))
                    throw new IOException("Invalid project directory " + dir);
            }
        }
        for (var entry : files.entrySet()) {
            Path file = root.resolve(entry.getKey());
            Files.createDirectories(file.getParent());
            Files.writeString(file, entry.getValue(), StandardOpenOption.CREATE_NEW);
            if (entry.getKey().equals("mvnw")) file.toFile().setExecutable(true);
        }
    }
}
