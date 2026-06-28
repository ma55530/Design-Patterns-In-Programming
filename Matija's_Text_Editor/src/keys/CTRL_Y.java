package keys;

import models.TextEditorModel;
import models.UndoManager;
import view.TextEditor;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class CTRL_Y implements KeyListener {
    TextEditor textEditor;

    public CTRL_Y(TextEditor view){
        this.textEditor = view;
        textEditor.addKeyListener(this);

    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override public void keyPressed(KeyEvent e) {
        if (e.isMetaDown() && !e.isShiftDown() && e.getKeyCode() == KeyEvent.VK_Y) {
            TextEditorModel model = textEditor.getModel();
            UndoManager undoManager = model.getUndoManager();
            undoManager.redo();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

}