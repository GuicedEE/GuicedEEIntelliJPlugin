// SPDX-License-Identifier: Apache-2.0
package com.guicedee.intellij.wizard;

import com.intellij.testFramework.fixtures.LightJavaCodeInsightFixtureTestCase;
import com.intellij.ui.SearchTextField;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JTabbedPane;
import java.awt.Component;
import java.awt.Container;
import java.util.function.Predicate;

public class AppBuilderPanelTest extends LightJavaCodeInsightFixtureTestCase {
    public void testSearchAndStackOverrides() {
        var panel = new AppBuilderPanel();
        var tabs = find(panel, JTabbedPane.class, component -> true);
        var stackSearch = find(tabs.getComponentAt(0), SearchTextField.class, component -> true);

        stackSearch.setText("jwt rest");
        assertNull(find(tabs.getComponentAt(0), JCheckBox.class, box -> box.getText().equals("Live Chat")));
        find(tabs.getComponentAt(0), JCheckBox.class, box -> box.getText().equals("JWT REST API")).doClick();
        assertEquals("Stacks (1)", tabs.getTitleAt(0));
        assertTrue(panel.options().selectedModules().containsAll(java.util.List.of("REST Services", "JWT")));

        tabs.setSelectedIndex(1);
        var modules = tabs.getComponentAt(1);
        var moduleSearch = find(modules, SearchTextField.class, component -> true);
        moduleSearch.setText("rest services");
        find(modules, JCheckBox.class, box -> box.getText().equals("REST Services")).doClick();
        assertFalse(panel.options().selectedModules().contains("REST Services"));

        tabs.setSelectedIndex(0);
        stackSearch.setText("live dashboard");
        var dashboard = find(tabs.getComponentAt(0), JCheckBox.class, box -> box.getText().equals("Live Dashboard"));
        dashboard.doClick();
        assertEquals("Stacks (2)", tabs.getTitleAt(0));
        assertFalse(panel.options().selectedModules().contains("REST Services"));

        stackSearch.setText("jwt rest");
        find(tabs.getComponentAt(0), JCheckBox.class, box -> box.getText().equals("JWT REST API")).doClick();
        assertTrue(panel.options().selectedModules().contains("OpenAPI"));
        assertFalse(panel.options().selectedModules().contains("REST Services"));

        var clear = find(panel, JButton.class, button -> button.getText().equals("Clear selection"));
        clear.doClick();
        assertEmpty(panel.options().selectedModules());
        assertFalse(clear.isEnabled());
        assertEquals("Stacks", tabs.getTitleAt(0));
    }

    private static <T extends Component> T find(Component component, Class<T> type, Predicate<T> matches) {
        if (type.isInstance(component) && matches.test(type.cast(component))) return type.cast(component);
        if (component instanceof Container container) {
            for (Component child : container.getComponents()) {
                T result = find(child, type, matches);
                if (result != null) return result;
            }
        }
        return null;
    }
}
