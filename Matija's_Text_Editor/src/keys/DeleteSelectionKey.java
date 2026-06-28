package keys;

import commands.DeleteRange;
import commands.EditAction;
import models.TextEditorModel;
import view.TextEditor;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class DeleteSelectionKey implements KeyListener {
    TextEditor textEditor;

    public DeleteSelectionKey(TextEditor view){
        this.textEditor = view;
        textEditor.addKeyListener(this);
        textEditor.setFocusable(true);
        textEditor.requestFocusInWindow();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_BACK_SPACE && e.isShiftDown()){
            TextEditorModel model = textEditor.getModel();
            if(model.getSelectionRange() != null){
                EditAction deleteRange = new DeleteRange(model, model.getSelectionRange());
                deleteRange.execute_do();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

}
