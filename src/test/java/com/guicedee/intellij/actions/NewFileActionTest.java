// SPDX-License-Identifier: Apache-2.0
package com.guicedee.intellij.actions;

import com.intellij.openapi.command.WriteCommandAction;
import com.intellij.psi.PsiManager;
import com.intellij.testFramework.fixtures.LightJavaCodeInsightFixtureTestCase;

public class NewFileActionTest extends LightJavaCodeInsightFixtureTestCase {
    public void testKotlinProvidersShareJavaDescriptor() throws Exception {
        var descriptor = myFixture.addFileToProject("src/main/java/module-info.java", "module demo {\n}");
        var dir = PsiManager.getInstance(getProject()).findDirectory(myFixture.getTempDirFixture()
                .findOrCreateDir("src/main/kotlin/demo"));
        var action = new GuicedEENewFileActionGroup.CreateGuicedEEFileAction(
                "Module", "Module", "GuicedEEModule.java");
        for (var name : new String[]{"First", "Second"}) {
            var file = WriteCommandAction.writeCommandAction(getProject())
                    .compute(() -> action.createFile(name, "GuicedEEModule.kt", dir));
            assertNotNull(file);
            assertTrue(file.getText(), file.getText().contains("package demo"));
        }
        String spi = "com.guicedee.client.services.lifecycle.IGuiceModule";
        var service = dir.getVirtualFile().getParent().getParent()
                .findFileByRelativePath("resources/META-INF/services/" + spi);
        assertNotNull(service);
        assertEquals("demo.First\ndemo.Second", new String(service.contentsToByteArray()));
        assertTrue(descriptor.getText(), descriptor.getText().contains("provides " + spi + " with demo.First,"));
        assertTrue(descriptor.getText().contains("demo.Second;"));
    }

    public void testJavaRestWithMaven() throws Exception {
        checkRest(false);
    }

    public void testKotlinRestWithGradle() throws Exception {
        checkRest(true);
    }

    private void checkRest(boolean kotlin) throws Exception {
        var build = myFixture.addFileToProject(kotlin ? "build.gradle.kts" : "pom.xml",
                kotlin ? "dependencies {\n}\n" : "<project><dependencies/><build><plugins/></build></project>");
        var descriptor = myFixture.addFileToProject("src/main/java/module-info.java",
                "module demo {\n requires transitive com.guicedee.guicedinjection;\n}");
        var dir = PsiManager.getInstance(getProject()).findDirectory(myFixture.getTempDirFixture()
                .findOrCreateDir("src/main/" + (kotlin ? "kotlin" : "java") + "/demo"));
        var action = new GuicedEENewFileActionGroup.CreateGuicedEEFileAction(
                "REST Service", "REST Service", "GuicedEERestService.java");
        String ext = kotlin ? ".kt" : ".java";
        for (var name : new String[]{"Orders", "Items"}) {
            var file = WriteCommandAction.writeCommandAction(getProject())
                    .compute(() -> action.createFile(name, "GuicedEERestService" + ext, dir));
            assertNotNull(file);
            assertEquals(name + ext, file.getName());
            assertTrue(file.getText(), file.getText().contains("@Path(\"/" + name.toLowerCase() + "\")"));
            var impl = dir.findSubdirectory("services").findFile(name + "Service" + ext);
            assertTrue(impl.getText(), impl.getText().contains("class " + name + "Service"));
        }
        String dep = kotlin ? "com.guicedee:rest" : "<artifactId>rest</artifactId>";
        assertTrue(build.getText(), build.getText().contains(dep));
        assertEquals(build.getText().indexOf(dep), build.getText().lastIndexOf(dep));
        String requires = "requires transitive com.guicedee.rest;";
        assertTrue(descriptor.getText(), descriptor.getText().contains(requires));
        assertEquals(descriptor.getText().indexOf(requires), descriptor.getText().lastIndexOf(requires));
    }
}
