package keys;

import graphics.GraphicalObject;
import model.DocumentModel;
import ui.Canvas;

import java.awt.event.KeyEvent;
import java.util.List;

// Tipka '+' : pomak selektiranih blize promatracu (veci Z).
public class IncreaseZKey extends SelectionKey {

    public IncreaseZKey(Canvas canvas, DocumentModel model) {
        super(canvas, model);
    }

    @Override
    protected boolean handles(int keyCode) {
        return keyCode == KeyEvent.VK_PLUS
                || keyCode == KeyEvent.VK_ADD
                || keyCode == KeyEvent.VK_EQUALS;
    }

    @Override
    protected void execute(List<GraphicalObject> selected) {
        // sortiranje sprjecava da susjedni selektirani poniste jedan drugome pomak.
        selected.sort((a, b) -> model.list().indexOf(b) - model.list().indexOf(a));
        for (GraphicalObject go : selected) {
            model.increaseZ(go);
        }
    }
}
