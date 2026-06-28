package keys;

import geometry.Point;
import ui.Canvas;
import ui.GUI;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

// sve mouse evente prosljeduje trenutnom stanju.
public class StateMouse extends MouseAdapter {

    private final Canvas canvas;
    private final GUI gui;

    public StateMouse(Canvas canvas, GUI gui) {
        this.canvas = canvas;
        this.gui = gui;
        canvas.addMouseListener(this);
        canvas.addMouseMotionListener(this);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        canvas.requestFocusInWindow();
        gui.getCurrentState().mouseDown(
                new Point(e.getX(), e.getY()),
                e.isShiftDown(),
                e.isMetaDown()
        );
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        gui.getCurrentState().mouseUp(
                new Point(e.getX(), e.getY()),
                e.isShiftDown(),
                e.isMetaDown()
        );
        canvas.repaint(); //da se linija od brisala izbrise 
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        gui.getCurrentState().mouseDragged(new Point(e.getX(), e.getY()));
        // eraser ne mijenja model dok crta krivulju, pa rucno trazimo repaint.
        // ostali drag-ovi (hot-point, body, draw-resize) ionako repaint dobivaju
        // kroz documentChange; swing svejedno zdruzi ova dva u jedan paint.
        canvas.repaint();
    }
}
