package com.guicedee.intellij.wizard;

import com.intellij.openapi.ui.Messages;
import com.intellij.ui.components.JBScrollPane;
import com.intellij.ui.components.JBTextField;
import com.intellij.util.ui.FormBuilder;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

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
        super(new BorderLayout(0, 6));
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
        var choices = new JPanel(new GridLayout(0, 2));
        for (String name : AppBuilder.CATALOG.modules()) {
            var box = new JCheckBox(name);
            modules.put(name, box);
            choices.add(box);
        }
        var presets = new JPanel(new GridLayout(0, 2));
        Map<AppBuilder.Stack,JCheckBox> stacks = new LinkedHashMap<>();
        for (var stack : AppBuilder.CATALOG.stacks()) {
            var box = new JCheckBox(stack.name());
            box.setToolTipText(String.join(", ", stack.modules()));
            stacks.put(stack, box);
            presets.add(box);
        }
        var manual = new java.util.HashSet<String>();
        modules.forEach((name, box) -> box.addActionListener(e -> {
            if (box.isSelected()) manual.add(name);
            else manual.remove(name);
        }));
        stacks.forEach((stack, box) -> box.addActionListener(e -> {
            for (var name : stack.modules()) {
                if (box.isSelected()) modules.get(name).setSelected(true);
                else if (!manual.contains(name) && stacks.entrySet().stream()
                        .noneMatch(s -> s.getValue().isSelected() && s.getKey().modules().contains(name)))
                    modules.get(name).setSelected(false);
            }
        }));
        tabs.addTab("Stacks", scroll(presets));
        var search = new com.intellij.ui.SearchTextField();
        search.setToolTipText("Filter modules");
        search.addDocumentListener(new com.intellij.ui.DocumentAdapter() {
            @Override protected void textChanged(javax.swing.event.DocumentEvent event) {
                String filter = search.getText().trim().toLowerCase(java.util.Locale.ROOT);
                choices.removeAll();
                modules.forEach((name, box) -> {
                    if (name.toLowerCase(java.util.Locale.ROOT).contains(filter)) choices.add(box);
                });
                choices.revalidate();
                choices.repaint();
            }
        });
        var modulePanel = new JPanel(new BorderLayout());
        modulePanel.add(search, BorderLayout.NORTH);
        modulePanel.add(scroll(choices));
        tabs.addTab("Modules", modulePanel);
        add(tabs);
        var clear = new JButton("Clear selection");
        clear.addActionListener(e -> {
            manual.clear();
            stacks.values().forEach(box -> box.setSelected(false));
            modules.values().forEach(box -> box.setSelected(false));
        });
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
        add(row(clear, preview, export), BorderLayout.SOUTH);
    }

    private static JComponent scroll(JPanel content) {
        var panel = new JPanel(new BorderLayout());
        panel.add(content, BorderLayout.NORTH);
        var scroll = new JBScrollPane(panel);
        scroll.setPreferredSize(new Dimension(520, 210));
        return scroll;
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
