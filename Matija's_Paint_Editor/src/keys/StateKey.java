package keys;

import ui.Canvas;
import ui.GUI;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

// esc ide kroz EscapeKey, sve ostalo se prosljeduje trenutnom stanju.
public class StateKey implements KeyListener {

    private final GUI gui;

    public StateKey(Canvas canvas, GUI gui) {
        this.gui = gui;
        canvas.addKeyListener(this);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) return;
        gui.getCurrentState().keyPressed(e.getKeyCode());
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}
}
