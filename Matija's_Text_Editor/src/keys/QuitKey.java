package keys;

import view.TextEditor;

import javax.swing.*;
import java.awt.Window;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class QuitKey implements KeyListener {
    TextEditor textEditor;

    public QuitKey(TextEditor view){
        this.textEditor = view;
        textEditor.addKeyListener(this);
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_ESCAPE){
            Window window = SwingUtilities.getWindowAncestor(textEditor);
            if (window != null) {
                window.dispose();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
}
