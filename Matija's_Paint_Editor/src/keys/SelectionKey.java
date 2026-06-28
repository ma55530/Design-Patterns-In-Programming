package keys;

import graphics.GraphicalObject;
import model.DocumentModel;
import ui.Canvas;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;

// Zajednicka osnova za tipkovnicke akcije alata "Selektiraj".
// Svaka konkretna tipka se sama registrira na canvas (kao EscapeKey) i djeluje
// nad trenutnom selekcijom. Ako selekcije nema, akcija je bezopasni no-op:
// selekcija postoji samo dok je aktivno stanje SelectShapeState (napustanjem
// tog stanja onLeaving() desektira sve), pa ove tipke u drugim alatima ne rade nista.
public abstract class SelectionKey implements KeyListener {

    protected final DocumentModel model;

    protected SelectionKey(Canvas canvas, DocumentModel model) {
        this.model = model;
        canvas.addKeyListener(this);
    }

    @Override
    public final void keyPressed(KeyEvent e) {
        if (!handles(e.getKeyCode())) return;
        execute(new ArrayList<>(model.getSelectedObjects()));
    }

    // Reagira li ova tipka na predani keyCode?
    protected abstract boolean handles(int keyCode);

    // Sto napraviti nad (kopijom) trenutne selekcije.
    protected abstract void execute(List<GraphicalObject> selected);

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}
}
