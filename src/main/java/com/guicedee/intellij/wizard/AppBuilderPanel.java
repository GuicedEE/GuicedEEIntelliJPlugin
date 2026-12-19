// SPDX-License-Identifier: Apache-2.0
package com.guicedee.intellij.wizard;

import com.intellij.openapi.ui.Messages;
import com.intellij.ui.DocumentAdapter;
import com.intellij.ui.SearchTextField;
import com.intellij.ui.components.JBLabel;
import com.intellij.util.ui.JBUI;
import com.intellij.ui.components.JBScrollPane;
import com.intellij.ui.components.JBTextField;
import com.intellij.util.ui.FormBuilder;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;

final class AppBuilderPanel extends JPanel {
    private final JTextField group = new JBTextField("com.example");
    private final JTextField artifact = new JBTextField("my-service");
    private final JTextField version = new JBTextField("1.0.0-SNAPSHOT");
    private final JTextField pkg = new JBTextField("com.example.myservice");
    private final JComboBox<String> build = new JComboBox<>(new String[]{"Maven", "Gradle"});
    private final JComboBox<String> language = new JComboBox<>(new String[]{"Java", "Kotlin"});
    private final JComboBox<String> runtime = new JComboBox<>(new String[]{"jvm", "jlink", "native"});
    private final JComboBox<AppBuilder.Target> deployment = new JComboBox<>();
    private final JCheckBox snapshot = new JCheckBox("Guiced snapshots", true);
    private final JCheckBox examples = new JCheckBox("Module starters");
    private final JCheckBox ai = new JCheckBox("AI examples");
    private final JCheckBox apm = new JCheckBox("APM skills");
    private final JCheckBox wasm = new JCheckBox("WebAssembly skill");
    private final Map<String,JCheckBox> modules = new LinkedHashMap<>();

    AppBuilderPanel() {
        super(new BorderLayout(0, JBUI.scale(8)));
        deployment.addItem(new AppBuilder.Target("none", "None"));
        AppBuilder.CATALOG.targets().forEach(deployment::addItem);
        wasm.setEnabled(false);
        apm.addItemListener(e -> wasm.setEnabled(apm.isSelected()));
        var form = FormBuilder.createFormBuilder()
                .addLabeledComponent("Group ID", group)
                .addLabeledComponent("Artifact ID", artifact)
                .addLabeledComponent("Version", version)
                .addLabeledComponent("Base package", pkg)
                .addLabeledComponent("Build", row(build, language, runtime, snapshot))
                .addLabeledComponent("Deployment", deployment)
                .addComponent(row(examples, ai, apm, wasm)).getPanel();
        add(form, BorderLayout.NORTH);

        var tabs = new JTabbedPane();
        var selection = new JBLabel();
        var clear = new JButton("Clear selection");
        var stacks = new LinkedHashMap<AppBuilder.Stack, JCheckBox>();
        var overrides = new LinkedHashMap<String, Boolean>();
        var stackRows = new LinkedHashMap<String, JComponent>();
        var moduleRows = new LinkedHashMap<String, JComponent>();
        for (var stack : AppBuilder.CATALOG.stacks()) {
            var box = new JCheckBox(stack.name());
            stacks.put(stack, box);
            String included = String.join(", ", stack.modules());
            var description = new JTextArea(included);
            description.setEditable(false);
            description.setFocusable(false);
            description.setOpaque(false);
            description.setLineWrap(true);
            description.setWrapStyleWord(true);
            description.setFont(UIManager.getFont("Label.font"));
            description.setForeground(com.intellij.util.ui.UIUtil.getContextHelpForeground());
            description.setBorder(JBUI.Borders.empty(0, 26, 6, 8));
            box.getAccessibleContext().setAccessibleDescription(included);
            var row = new JPanel(new BorderLayout());
            row.add(box, BorderLayout.NORTH);
            row.add(description, BorderLayout.CENTER);
            stackRows.put(stack.name() + " " + included, row);
        }
        for (String name : AppBuilder.CATALOG.modules()) {
            var box = new JCheckBox(name);
            var row = new JPanel(new BorderLayout());
            row.add(box, BorderLayout.WEST);
            modules.put(name, box);
            moduleRows.put(name, row);
        }

        tabs.addTab("Stacks", filterable("Search stacks by name or module", stackRows));
        tabs.addTab("Modules", filterable("Search modules", moduleRows));
        Runnable update = () -> {
            Set<String> included = new HashSet<>();
            stacks.forEach((stack, box) -> {
                if (box.isSelected()) included.addAll(stack.modules());
            });
            // An exclusion applies while at least one selected stack supplies the module.
            overrides.entrySet().removeIf(entry -> !entry.getValue() && !included.contains(entry.getKey()));
            modules.forEach((name, box) -> box.setSelected(overrides.getOrDefault(name, included.contains(name))));
            long count = modules.values().stream().filter(AbstractButton::isSelected).count();
            long stackCount = stacks.values().stream().filter(AbstractButton::isSelected).count();
            selection.setText(count == 1 ? "1 module selected" : count + " modules selected");
            tabs.setTitleAt(0, stackCount == 0 ? "Stacks" : "Stacks (" + stackCount + ")");
            clear.setEnabled(count > 0 || stackCount > 0);
        };
        stacks.values().forEach(box -> box.addActionListener(e -> update.run()));
        modules.forEach((name, box) -> box.addActionListener(e -> {
            overrides.put(name, box.isSelected());
            update.run();
        }));
        clear.addActionListener(e -> {
            overrides.clear();
            stacks.values().forEach(box -> box.setSelected(false));
            update.run();
        });
        update.run();
        add(tabs, BorderLayout.CENTER);
        var preview = new JButton("Preview files");
        preview.addActionListener(e -> preview());
        var export = new JButton("Export ZIP");
        export.addActionListener(e -> {
            var config = options();
            try {
                config.validate();
                var chooser = new JFileChooser();
                chooser.setSelectedFile(new java.io.File(config.artifactId() + ".zip"));
                if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION)
                    AppBuilder.exportZip(chooser.getSelectedFile().toPath(), config);
            } catch (java.nio.file.FileAlreadyExistsException ex) {
                Messages.showErrorDialog(this, "Choose a new file name.", "ZIP Already Exists");
            } catch (RuntimeException | java.io.IOException ex) {
                Messages.showErrorDialog(this, ex.getMessage(), "Cannot Export Project");
            }
        });
        var footer = new JPanel(new BorderLayout(JBUI.scale(8), 0));
        footer.add(selection, BorderLayout.WEST);
        footer.add(row(clear, preview, export), BorderLayout.EAST);
        add(footer, BorderLayout.SOUTH);
    }

    private static JComponent filterable(String prompt, Map<String, JComponent> rows) {
        var search = new SearchTextField();
        search.getTextEditor().getEmptyText().setText(prompt);
        search.getTextEditor().getAccessibleContext().setAccessibleName(prompt);
        var content = new JPanel(new GridBagLayout());
        var constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        var topAligned = new JPanel(new BorderLayout());
        topAligned.add(content, BorderLayout.NORTH);
        var scroll = new JBScrollPane(topAligned);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setPreferredSize(JBUI.size(520, 240));
        Runnable filter = () -> {
            String[] words = search.getText().strip().toLowerCase(Locale.ROOT).split("\\s+");
            content.removeAll();
            rows.forEach((keywords, row) -> {
                String value = keywords.toLowerCase(Locale.ROOT);
                if (java.util.Arrays.stream(words).allMatch(value::contains)) content.add(row, constraints);
            });
            if (content.getComponentCount() == 0) {
                var empty = new JBLabel("No matches");
                empty.setBorder(JBUI.Borders.empty(8));
                content.add(empty, constraints);
            }
            scroll.getVerticalScrollBar().setValue(0);
            content.revalidate();
            content.repaint();
        };
        search.addDocumentListener(new DocumentAdapter() {
            @Override protected void textChanged(DocumentEvent event) { filter.run(); }
        });
        filter.run();
        var panel = new JPanel(new BorderLayout(0, JBUI.scale(4)));
        panel.add(search, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private static JPanel row(Component... components) {
        var panel = new JPanel(new FlowLayout(FlowLayout.LEADING, 3, 0));
        for (var component : components) panel.add(component);
        return panel;
    }

    AppBuilder.Options options() {
        return new AppBuilder.Options(group.getText().trim(), artifact.getText().trim(),
                version.getText().trim(), pkg.getText().trim(), build.getSelectedIndex() == 1,
                language.getSelectedIndex() == 1, snapshot.isSelected(), (String) runtime.getSelectedItem(),
                deployment.getItemAt(deployment.getSelectedIndex()).id(), examples.isSelected(), ai.isSelected(),
                apm.isSelected(), apm.isSelected() && wasm.isSelected(),
                modules.keySet().stream().filter(name -> modules.get(name).isSelected()).toList());
    }

    private void preview() {
        try {
            var files = AppBuilder.generate(options());
            var paths = new JComboBox<>(files.keySet().toArray(String[]::new));
            var text = new JTextArea(26, 84);
            text.setEditable(false);
            paths.addActionListener(e -> {
                text.setText(files.get(paths.getSelectedItem()));
                text.setCaretPosition(0);
            });
            paths.setSelectedIndex(0);
            var panel = new JPanel(new BorderLayout());
            panel.add(paths, BorderLayout.NORTH);
            panel.add(new JBScrollPane(text));
            JOptionPane.showMessageDialog(this, panel, "Project files", JOptionPane.PLAIN_MESSAGE);
        } catch (RuntimeException e) {
            Messages.showErrorDialog(this, e.getMessage(), "Cannot Preview Project");
        }
    }
}
