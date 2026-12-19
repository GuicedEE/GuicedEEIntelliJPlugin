// SPDX-License-Identifier: Apache-2.0
package com.guicedee.intellij.wizard;

import com.intellij.testFramework.fixtures.LightJavaCodeInsightFixtureTestCase;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.xml.parsers.DocumentBuilderFactory;

public class SdkNativeWizardGenerationTest extends LightJavaCodeInsightFixtureTestCase {
    public void testAppBuilderAndCustomWizardModes() throws Exception {
        var data = new GuicedEEProjectWizardData();
        var step = new GuicedEEProjectWizardStep(null, data);
        var tabs = (javax.swing.JTabbedPane) step.getComponent();
        assertTrue(step.validate());
        step.updateDataModel();
        assertEquals("my-service", data.builderOptions.artifactId());
        assertTrue(data.builderOptions.snapshot());
        assertTrue(AppBuilder.generate(data.builderOptions).containsKey("pom.xml"));
        tabs.setSelectedIndex(1);
        step.updateDataModel();
        assertNull(data.builderOptions);
    }

    public void testPackagingChoicesAreExclusiveAndSdkControlsPersist() throws Exception {
        var data = new GuicedEEProjectWizardData();
        var step = new GuicedEEProjectWizardStep(null, data);
        var nativeChoice = checkbox(step, "myNativeImageCheckBox");
        var jlinkChoice = checkbox(step, "myJlinkPackagingCheckBox");
        jlinkChoice.doClick();
        nativeChoice.doClick();
        assertTrue(nativeChoice.isSelected());
        assertFalse(jlinkChoice.isSelected());
        jlinkChoice.doClick();
        assertFalse(nativeChoice.isSelected());
        assertTrue(jlinkChoice.isSelected());
        nativeChoice.doClick();
        checkbox(step, "myModuleCloudCheckBox").doClick();
        checkbox(step, "myFirebaseAdminCheckBox").doClick();
        checkbox(step, "myCommercetoolsCheckBox").doClick();
        step.updateDataModel();
        assertTrue(data.isNativeImagePackaging());
        assertFalse(data.isJlinkPackaging());
        assertTrue(data.getModules().get(0).isFirebaseAdmin());
        assertTrue(data.getModules().get(0).isCommercetools());
    }

    public void testAppBuilderOptionsPersistAndGenerateForMavenAndGradle() throws Exception {
        for (boolean gradle : new boolean[] {false, true}) {
            for (boolean multi : new boolean[] {false, true}) {
                var builder = new GuicedEEProjectTemplateBuilder();
                var data = data(builder);
                var step = new GuicedEEProjectWizardStep(null, data);
                checkbox(step, "myModuleWebReactiveCheckBox").doClick();
                checkbox(step, "myModuleWebReactiveHttpProxyCheckBox").doClick();
                checkbox(step, "myModuleWebReactiveGrpcCheckBox").doClick();
                checkbox(step, "myModuleCerialCheckBox").doClick();
                checkbox(step, "myModuleMicroProfileCheckBox").doClick();
                checkbox(step, "myModuleMicroProfileMetricsCheckBox").doClick();
                step.updateDataModel();
                data.setUseGradle(gradle);
                data.setMultiModuleProject(multi);
                var module = data.getModules().getFirst();
                module.setDatabase(true);
                module.setDatabaseJDBC(true);

                Path root = generate(builder, multi ? "createMultiModuleProject" : "createSingleModuleProject");
                Path app = multi ? root.resolve(module.getArtifactId().replace(data.getArtifactId() + "-", "")) : root;
                String buildFile = gradle ? "build.gradle.kts" : "pom.xml";
                String rootBuild = Files.readString(root.resolve(buildFile));
                String build = Files.readString(app.resolve(buildFile));
                String descriptor = Files.readString(app.resolve("src/main/java/module-info.java"));
                assertTrue(build.contains(gradle
                        ? "implementation(\"com.guicedee:persistence\")"
                        : "<groupId>com.guicedee</groupId>\n            <artifactId>persistence</artifactId>"));
                for (String dependency : new String[] {
                    "vertx-http-proxy",
                    "vertx-grpc-server",
                    "vertx-grpc-client",
                    "vertx-codegen-api",
                    "cerial",
                    "metrics"
                }) {
                    assertTrue(build.contains(dependency));
                }
                for (String jpmsModule : new String[] {
                    "io.vertx.httpproxy",
                    "io.vertx.grpc.server",
                    "io.vertx.grpc.client",
                    "com.guicedee.cerial",
                    "com.guicedee.metrics"
                }) {
                    assertTrue(descriptor.contains(jpmsModule + ";"));
                }
                Path packageDir =
                        app.resolve("src/main/java").resolve(data.getGroupId().replace('.', '/'));
                assertTrue(Files.exists(packageDir.resolve("WebApplication.java")));
                assertTrue(rootBuild.contains("2.8.0-SNAPSHOT"));
                assertTrue(rootBuild.contains(
                        gradle
                                ? "platform(\"com.guicedee:bom:2.8.0-SNAPSHOT\")"
                                : "<groupId>com.guicedee</groupId>\n                <artifactId>bom</artifactId>"));
                if (!gradle) {
                    assertTrue(rootBuild.contains("<guiced.version>2.8.0-SNAPSHOT</guiced.version>"));
                    assertTrue(rootBuild.contains("<version>${guiced.version}</version>"));
                }
                int central = rootBuild.indexOf(gradle ? "mavenCentral()" : "<id>central</id>");
                int release = rootBuild.indexOf("https://maven.guiced.net/releases/");
                int snapshot = rootBuild.indexOf("https://maven.guiced.net/snapshots/");
                assertTrue(central >= 0 && central < release && release < snapshot);
                assertFalse(rootBuild.contains("https://maven.pkg.github.com/guicedee/packages"));
                if (gradle) {
                    assertTrue(rootBuild.contains("releasesOnly()"));
                    assertTrue(rootBuild.contains("snapshotsOnly()"));
                    assertFalse(rootBuild.contains("environmentVariable(\"GITHUB_TOKEN\")"));
                    assertTrue(rootBuild.contains("includeGroupByRegex(\"com[.]guicedee([.].*)?\")"));
                } else {
                    DocumentBuilderFactory.newInstance()
                            .newDocumentBuilder()
                            .parse(root.resolve(buildFile).toFile());
                    assertTrue(rootBuild.contains("<snapshots><enabled>true</enabled></snapshots>"));
                }
                if (multi) {
                    assertFalse(build.contains("https://maven.guiced.net/"));
                }
            }
        }
    }

    private javax.swing.JCheckBox checkbox(GuicedEEProjectWizardStep step, String name) throws Exception {
        var field = GuicedEEProjectWizardStep.class.getDeclaredField(name);
        field.setAccessible(true);
        return (javax.swing.JCheckBox) field.get(step);
    }

    public void testAuthProvidersUseVertxArtifactsInMavenAndGradle() throws Exception {
        for (boolean gradle : new boolean[] {false, true}) {
            var builder = new GuicedEEProjectTemplateBuilder();
            var data = data(builder);
            data.setUseGradle(gradle);
            var module = data.addModule("Orders", "orders");
            module.setWebReactive(true);
            module.setAuthOAuth2(true);
            module.setAuthAbac(true);
            module.setAuthOtp(true);
            module.setAuthPropertyFile(true);
            module.setAuthLdap(true);
            module.setAuthHtpasswd(true);
            module.setAuthHtdigest(true);
            Path root = generate(builder, "createSingleModuleProject");
            String build = Files.readString(root.resolve(gradle ? "build.gradle.kts" : "pom.xml"));
            String descriptor = Files.readString(root.resolve("src/main/java/module-info.java"));
            for (String provider :
                    new String[] {"oauth2", "abac", "otp", "properties", "ldap", "htpasswd", "htdigest"}) {
                String artifact = "vertx-auth-" + provider;
                assertTrue(build.contains(
                        gradle
                                ? "io.vertx:" + artifact
                                : "<groupId>io.vertx</groupId>\n            <artifactId>" + artifact
                                        + "</artifactId>"));
                assertTrue(descriptor.contains("requires transitive io.vertx.auth." + provider + ";"));
            }
        }
    }

    public void testSdkSelectionsAreIndependentInMavenAndGradle() throws Exception {
        for (boolean gradle : new boolean[] {false, true}) {
            for (boolean firebase : new boolean[] {false, true}) {
                var builder = new GuicedEEProjectTemplateBuilder();
                var data = data(builder);
                data.setUseGradle(gradle);
                var module = data.addModule("Orders", "orders");
                module.setCloud(true);
                module.setFirebaseAdmin(firebase);
                module.setCommercetools(!firebase);
                Path root = generate(builder, "createSingleModuleProject");
                String build = Files.readString(root.resolve(gradle ? "build.gradle.kts" : "pom.xml"));
                String descriptor = Files.readString(root.resolve("src/main/java/module-info.java"));
                assertEquals(firebase, build.contains("firebase-admin"));
                assertEquals(!firebase, build.contains("commercetools"));
                assertTrue(build.contains(gradle ? "com.guicedee.services:" : "<groupId>com.guicedee.services</groupId>"));
                assertEquals(firebase, descriptor.contains("requires firebase.admin;"));
                assertEquals(!firebase, descriptor.contains("requires commercetools.sdk.java.api;"));
                assertFalse(build.contains("com.guicedee:native-image"));
                assertFalse(Files.exists(root.resolve("NativeBuild.java")));
                if (!gradle)
                    DocumentBuilderFactory.newInstance()
                            .newDocumentBuilder()
                            .parse(root.resolve("pom.xml").toFile());
            }
        }
    }

    public void testNativeStarterForSingleAndMultiModuleMavenAndGradle() throws Exception {
        for (boolean gradle : new boolean[] {false, true}) {
            for (boolean multi : new boolean[] {false, true}) {
                var builder = new GuicedEEProjectTemplateBuilder();
                var data = data(builder);
                var step = new GuicedEEProjectWizardStep(null, data);
                checkbox(step, "myJlinkPackagingCheckBox").doClick();
                checkbox(step, "myNativeImageCheckBox").doClick();
                step.updateDataModel();
                assertTrue(data.isNativeImagePackaging());
                assertFalse(data.isJlinkPackaging());
                data.setGroupId("example.orders");
                data.setArtifactId("orders");
                data.setUseGradle(gradle);
                data.setMultiModuleProject(multi);
                assertEquals(1, data.getModules().size());
                var module = data.getModules().getFirst();
                module.setArtifactId("orders");
                module.setCloud(true);
                module.setFirebaseAdmin(true);
                module.setCommercetools(true);
                Path project = generate(builder, multi ? "createMultiModuleProject" : "createSingleModuleProject");
                Path root = multi ? project.resolve("orders") : project;
                String descriptor = Files.readString(root.resolve("src/main/java/module-info.java"));
                assertTrue(descriptor.contains("requires com.guicedee.nativeimage;"));
                assertTrue(descriptor.contains("provides com.guicedee.client.services.IGuiceDiscovery"));
                assertTrue(descriptor.contains("provides com.guicedee.nativeimage.GuiceNativeConfiguration"));
                Path source = root.resolve("src/main/java/example/orders");
                String application = Files.readString(source.resolve("Application.java"));
                assertTrue(application.contains("System.setProperty(\"GUICEDEE_DISCOVERY_MODE\", \"spi\")"));
                assertFalse(application.contains("setServiceLoadWithClassPath(true)"));
                assertTrue(Files.readString(source.resolve("ApplicationDiscovery.java"))
                        .contains("example.orders.Application.class"));
                assertTrue(Files.readString(source.resolve("NativeConfiguration.java"))
                        .contains("registration.reflect("));
                assertTrue(Files.readString(source.resolve("NativeConfiguration.java"))
                        .contains("Integer.class"));
                assertTrue(Files.readString(source.resolve("NativeConfiguration.java"))
                        .contains("com.guicedee.client.scopes.CallScopeProperties"));
                assertTrue(Files.readString(
                                root.resolve(
                                        "src/main/resources/META-INF/native-image/example.orders/orders/reachability-metadata.json"))
                        .contains("com.guicedee.guicedinjection.injections.ContextBinderGuice"));
                Path services = root.resolve("src/main/resources/META-INF/services");
                assertEquals("example.orders.ApplicationDiscovery",
                        Files.readString(services.resolve("com.guicedee.client.services.IGuiceDiscovery")).strip());
                assertEquals("example.orders.NativeConfiguration",
                        Files.readString(services.resolve("com.guicedee.nativeimage.GuiceNativeConfiguration")).strip());
                assertFalse(Files.exists(project.resolve("jlink")));
                assertFalse(Files.readString(root.resolve("NATIVE.md")).contains("@ARTIFACT@"));
                assertTrue(Files.readString(root.resolve("NATIVE.md")).contains("orders/example.orders.Application"));
                String build = Files.readString(root.resolve(gradle ? "build.gradle.kts" : "pom.xml"));
                assertTrue(build.contains(
                        gradle
                                ? "com.guicedee:native-image"
                                : "<groupId>com.guicedee</groupId><artifactId>native-image</artifactId>"));
                assertTrue(build.contains("firebase-admin"));
                assertTrue(build.contains("commercetools"));
                if (gradle) assertTrue(build.contains("copyNativeDependencies"));
                else
                    DocumentBuilderFactory.newInstance()
                            .newDocumentBuilder()
                            .parse(root.resolve("pom.xml").toFile());
            }
        }
    }

    private GuicedEEProjectWizardData data(GuicedEEProjectTemplateBuilder builder) throws Exception {
        var field = GuicedEEProjectTemplateBuilder.class.getDeclaredField("myWizardData");
        field.setAccessible(true);
        var data = (GuicedEEProjectWizardData) field.get(builder);
        data.setGroupId("example.orders");
        data.setArtifactId("orders");
        return data;
    }

    private Path generate(GuicedEEProjectTemplateBuilder builder, String name) throws Exception {
        Path root = com.intellij.openapi.util.io.FileUtil.createTempDirectory("sdk-native-wizard", "test", true)
                .toPath();
        var method = GuicedEEProjectTemplateBuilder.class.getDeclaredMethod(name, java.io.File.class);
        method.setAccessible(true);
        method.invoke(builder, root.toFile());
        return root;
    }
}
