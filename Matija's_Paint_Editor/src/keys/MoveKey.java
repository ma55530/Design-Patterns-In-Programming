package keys;

import geometry.Point;
import graphics.GraphicalObject;
import model.DocumentModel;
import ui.Canvas;

import java.util.List;

// Pomicanje selektiranih objekata u jednom smjeru, uz akceleraciju:
// uzastopni brzi pritisci (unutar 120 ms) povecavaju korak, cap je 40.
// Pauza dulja od 120 ms resetira korak na 1. Konkretne strelice samo zadaju
// svoj keyCode i smjer (dx, dy).
public abstract class MoveKey extends SelectionKey {

    private static final int MAX_ARROW_ACCEL = 40;
    private static final long ARROW_ACCEL_WINDOW_MS = 120;

    private long lastArrowTime = 0;
    private int arrowAccel = 1;

    protected MoveKey(Canvas canvas, DocumentModel model) {
        super(canvas, model);
    }

    protected abstract int keyCode();
    protected abstract int dx();
    protected abstract int dy();

    @Override
    protected boolean handles(int kc) {
        return kc == keyCode();
    }

    @Override
    protected void execute(List<GraphicalObject> selected) {
        if (selected.isEmpty()) return;

        long now = System.currentTimeMillis();
        if (now - lastArrowTime < ARROW_ACCEL_WINDOW_MS) {
            arrowAccel = Math.min(arrowAccel + 5, MAX_ARROW_ACCEL);
        } else {
            arrowAccel = 1;
        }
        lastArrowTime = now;

        Point delta = new Point(dx() * arrowAccel, dy() * arrowAccel);
        for (GraphicalObject go : selected) {
            go.translate(delta);
        }
    }
}
