package keys;

import state.IdleState;
import ui.Canvas;
import ui.GUI;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class EscapeKey implements KeyListener {

    private final GUI gui;

    public EscapeKey(Canvas canvas, GUI gui) {
        this.gui = gui;
        canvas.addKeyListener(this);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            gui.setCurrentState(new IdleState());
        }
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}
}
