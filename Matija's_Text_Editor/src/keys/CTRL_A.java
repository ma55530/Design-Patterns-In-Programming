package keys;

import models.TextEditorModel;
import view.TextEditor;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class CTRL_A implements KeyListener {
    TextEditor textEditor;

    public CTRL_A(TextEditor view){
        this.textEditor = view;
        textEditor.addKeyListener(this);

    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override public void keyPressed(KeyEvent e) {
        if (e.isMetaDown() && e.getKeyCode() == KeyEvent.VK_A) {
            textEditor.getModel().selectAll();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

}
