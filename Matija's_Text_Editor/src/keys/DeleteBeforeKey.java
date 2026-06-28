package keys;

import view.TextEditor;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class DeleteBeforeKey implements KeyListener {
    TextEditor textEditor;

    public DeleteBeforeKey(TextEditor view){
        this.textEditor = view;
        textEditor.addKeyListener(this);
        textEditor.setFocusable(true);
        textEditor.requestFocusInWindow();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_BACK_SPACE && !e.isAltDown()){
            this.textEditor.getModel().deleteBefore();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

}
