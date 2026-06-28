package keys;

import commands.DeleteRange;
import commands.EditAction;
import models.TextEditorModel;
import view.TextEditor;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class CTRL_X implements KeyListener {
    TextEditor textEditor;

    public CTRL_X(TextEditor view){
        this.textEditor = view;
        textEditor.addKeyListener(this);

    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override public void keyPressed(KeyEvent e) {
        if (e.isMetaDown() && e.getKeyCode() == KeyEvent.VK_X) {
            TextEditorModel model = textEditor.getModel();
            String text = model.getSelectedText();

            if (!text.isEmpty()) {
                model.getClipboard().push(text);
                EditAction deleteRange = new DeleteRange(model, model.getSelectionRange());
                deleteRange.execute_do();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

}
