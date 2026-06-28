package ui;

import state.IdleState;
import state.State;

import javax.swing.JFrame;

public class GUI extends JFrame {

    private State currentState = new IdleState();
    private Canvas canvas;
    private StatusBar statusBar;

    public GUI() {
        setTitle("ZEMRIS Painter");
    }

    public void setCanvas(Canvas canvas) {
        this.canvas = canvas;
    }

    public void setStatusBar(StatusBar statusBar) {
        this.statusBar = statusBar;
        statusBar.update(currentState);
    }

    public State getCurrentState() {
        return currentState;
    }

    public void setCurrentState(State newState) {
        currentState.onLeaving();
        currentState = newState;
        if (canvas != null) {
            canvas.repaint();
            // gumbi alatne trake preuzmu fokus tipkovnice na klik; vracamo ga
            // platnu da Escape (i ostale tipke alata) rade odmah nakon odabira alata.
            canvas.requestFocusInWindow();
        }
        if (statusBar != null) statusBar.update(currentState);
    }
}
