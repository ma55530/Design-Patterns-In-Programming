package keys;

import models.TextEditorModel;
import models.UndoManager;
import view.TextEditor;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class CTRL_Z implements KeyListener {
    TextEditor textEditor;

    public CTRL_Z(TextEditor view){
        this.textEditor = view;
        textEditor.addKeyListener(this);
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override public void keyPressed(KeyEvent e) {
        if (e.isMetaDown() && !e.isShiftDown() &&e.getKeyCode() == KeyEvent.VK_Z) {
            TextEditorModel model = textEditor.getModel();

            UndoManager undoManager = model.getUndoManager();

            undoManager.undo();

        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

}