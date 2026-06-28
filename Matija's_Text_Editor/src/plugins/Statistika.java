package plugins;


import models.ClipboardStack;
import models.TextEditorModel;
import models.UndoManager;

import javax.swing.*;
import java.util.List;

public class Statistika implements Plugin {


    @Override
    public String getName() {
        return "Statistika";
    }

    @Override
    public String getDescription() {
        return "Count rows, words and characters in document";
    }

    @Override
    public void execute(TextEditorModel model, UndoManager undoManager, ClipboardStack clipboardStack) {
        int no_lines = 0;
        int no_words = 0;
        int no_chars = 0;

        List<String> lines = model.getLines();

        no_lines = lines.size();

        for(String line : lines){
            String[] words = line.split(" ");


            no_words += words.length;

            for(String word : words){
                no_chars += word.length();
            }
        }


        JOptionPane.showMessageDialog(null,
                "Lines: " + no_lines + "\nWords: " + no_words +
                        "\nCharacters: " + no_chars,
                "Document stats",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
