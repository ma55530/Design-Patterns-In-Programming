package view;

import models.Location;
import models.TextEditorModel;
import plugins.Plugin;
import plugins.PluginFactory;

import javax.swing.*;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class MenuBar extends JMenuBar {

    public MenuBar(JFrame frame, TextEditor editor, EditorActions actions) {
        TextEditorModel model = editor.getModel();

        JMenu file = new JMenu("File");
        file.add(plainItem("Open", () -> openFile(frame, editor), editor));
        file.add(plainItem("Save", () -> saveFile(frame, editor), editor));
        file.addSeparator();
        file.add(plainItem("Exit", frame::dispose, editor));

        JMenu edit = new JMenu("Edit");
        edit.add(new JMenuItem(actions.undo));
        edit.add(new JMenuItem(actions.redo));
        edit.addSeparator();
        edit.add(new JMenuItem(actions.cut));
        edit.add(new JMenuItem(actions.copy));
        edit.add(new JMenuItem(actions.paste));
        edit.add(new JMenuItem(actions.pasteAndTake));
        edit.addSeparator();
        edit.add(new JMenuItem(actions.deleteSelection));
        edit.add(new JMenuItem(actions.clearDocument));

        JMenu move = new JMenu("Move");
        move.add(new JMenuItem(actions.moveToStart));
        move.add(new JMenuItem(actions.moveToEnd));

        //special pluginsMenu
        JMenu pluginsMenu = new JMenu("Plugins");
        loadPlugins(pluginsMenu, model, editor);

        add(file);
        add(edit);
        add(move);
        if (pluginsMenu.getItemCount() > 0) add(pluginsMenu);
    }

    private JMenuItem plainItem(String label, Runnable action, TextEditor editor) {
        JMenuItem mi = new JMenuItem(label);
        mi.addActionListener(e -> {
            action.run();
            editor.requestFocusInWindow();
        });
        return mi;
    }

    private void openFile(JFrame frame, TextEditor editor) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(frame) != JFileChooser.APPROVE_OPTION) return;
        try {
            String content = Files.readString(chooser.getSelectedFile().toPath());
            List<String> newLines = new ArrayList<>(List.of(content.split("\n", -1)));

            if (newLines.isEmpty()) {
                newLines.add("");
            }

            TextEditorModel model = editor.getModel();
            model.setLines(newLines);
            model.setCursorLocation(new Location(0, 0));
            model.setSelectionRange(null);

            model.notifyTextObservers();
            model.notifyCursorObservers();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Could not open file: " + ex.getMessage(),
                    "Open failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveFile(JFrame frame, TextEditor editor) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(frame) != JFileChooser.APPROVE_OPTION) return;
        try {
            String content = String.join("\n", editor.getModel().getLines());
            Files.writeString(chooser.getSelectedFile().toPath(), content);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Could not save file: " + ex.getMessage(),
                    "Save failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadPlugins(JMenu pluginsMenu, TextEditorModel model, TextEditor editor) {
        for (Plugin plugin : PluginFactory.discoverPlugins()) {
            JMenuItem item = new JMenuItem(plugin.getName());
            item.setToolTipText(plugin.getDescription());
            item.addActionListener(e -> {
                plugin.execute(model, model.getUndoManager(), model.getClipboard());
                editor.requestFocusInWindow();
            });
            pluginsMenu.add(item);
        }
    }
}
