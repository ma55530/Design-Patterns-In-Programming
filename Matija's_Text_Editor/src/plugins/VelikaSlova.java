package plugins;

import models.ClipboardStack;
import models.TextEditorModel;
import models.UndoManager;

import java.util.ArrayList;
import java.util.List;

public class VelikaSlova implements Plugin{
    @Override
    public String getName() {
        return "Velika Slova";
    }

    @Override
    public String getDescription() {
        return "Capitalize the words!";
    }

    @Override
    public void execute(TextEditorModel model, UndoManager undoManager, ClipboardStack clipboardStack) {
        List<String> lines = model.getLines();
        List<String> newLines = new ArrayList<>();

        for (String line : lines) {

            StringBuilder newLine = new StringBuilder();

            String[] words = line.split(" ");

            for (int i = 0; i < words.length; i++) {

                String word = words[i];

                if (!word.isEmpty()) {
                    word = Character.toUpperCase(word.charAt(0)) + word.substring(1);
                }

                newLine.append(word);

                if (i < words.length - 1) {
                    newLine.append(" ");
                }
            }

            newLines.add(newLine.toString());
        }

        model.setLines(newLines);

        model.notifyTextObservers();
        model.notifyCursorObservers();
    }
}
