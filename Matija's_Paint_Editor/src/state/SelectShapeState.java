package state;

import geometry.Point;
import geometry.Rectangle;
import graphics.GraphicalObject;
import model.DocumentModel;
import rendering.Renderer;

import java.util.ArrayList;
import java.util.List;

public class SelectShapeState implements State {

    private static final int HOT_POINT_HALF_SIZE = 4;

    private final DocumentModel model;

    //implemented mouse dragging so I dont need to use keys
    private enum DragMode { NONE, HOT_POINT, OBJECT }
    private DragMode dragMode = DragMode.NONE;

    private GraphicalObject draggedHotPointOwner = null;
    private int draggedHotPointIndex = -1;

    // posljednja pozicija misa pri body-drag-u. razlika do trenutne je delta translacije.
    private Point lastDragPoint = null;

    public SelectShapeState(DocumentModel model) {
        this.model = model;
    }

    @Override
    public void mouseDown(Point mousePoint, boolean shiftDown, boolean ctrlDown) {
        List<GraphicalObject> selected = model.getSelectedObjects();

        // hot-point drag radi samo ako je tocno jedan objekt selektiran (po specu).
        if (selected.size() == 1) {
            GraphicalObject only = selected.get(0);
            int hpIndex = model.findSelectedHotPoint(only, mousePoint);
            if (hpIndex >= 0) {
                dragMode = DragMode.HOT_POINT;
                draggedHotPointOwner = only;
                draggedHotPointIndex = hpIndex;
                only.setHotPointSelected(hpIndex, true);
                return;
            }
        }

        GraphicalObject hit = model.findSelectedGraphicalObject(mousePoint);

        // klik na vec selektirani objekt bez cmd starta drag svih selektiranih.
        if (hit != null && hit.isSelected() && !ctrlDown) {
            dragMode = DragMode.OBJECT;
            lastDragPoint = mousePoint;
            return;
        }

        if (!ctrlDown) {
            for (GraphicalObject go : new ArrayList<>(model.getSelectedObjects())) {
                if (go != hit) go.setSelected(false);
            }
        }
        if (hit != null) {
            hit.setSelected(true);
        }
    }

    @Override
    public void mouseUp(Point mousePoint, boolean shiftDown, boolean ctrlDown) {
        if (dragMode == DragMode.HOT_POINT) {
            draggedHotPointOwner.setHotPointSelected(draggedHotPointIndex, false);
        }
        dragMode = DragMode.NONE;
        draggedHotPointOwner = null;
        draggedHotPointIndex = -1;
        lastDragPoint = null;
    }

    @Override
    public void mouseDragged(Point mousePoint) {
        if (dragMode == DragMode.HOT_POINT) {
            draggedHotPointOwner.setHotPoint(draggedHotPointIndex, mousePoint);
            return;
        }
        if (dragMode == DragMode.OBJECT) {
            Point delta = mousePoint.difference(lastDragPoint);
            for (GraphicalObject go : new ArrayList<>(model.getSelectedObjects())) {
                go.translate(delta);
            }
            lastDragPoint = mousePoint;
        }
    }

    @Override
    public void keyPressed(int keyCode) {
        //keys!!
    }

    @Override
    public void afterDraw(Renderer r, GraphicalObject go) {
        if (!go.isSelected()) return;
        drawBoundingBox(r, go.getBoundingBox());
        if (model.getSelectedObjects().size() == 1) {
            drawHotPoints(r, go);
        }
    }

    @Override
    public void afterDraw(Renderer r) {}

    @Override
    public void onLeaving() {
        // napustanjem ovog stanja automatski desektiraj sve selektirane objekte.
        for (GraphicalObject go : new ArrayList<>(model.getSelectedObjects())) {
            go.setSelected(false);
        }
    }

    @Override
    public String getStateName() {
        return "Selektiraj";
    }

    private void drawBoundingBox(Renderer r, Rectangle b) {
        int x1 = b.getX();
        int y1 = b.getY();
        int x2 = x1 + b.getWidth();
        int y2 = y1 + b.getHeight();
        Point tl = new Point(x1, y1);
        Point tr = new Point(x2, y1);
        Point br = new Point(x2, y2);
        Point bl = new Point(x1, y2);
        r.drawLine(tl, tr);
        r.drawLine(tr, br);
        r.drawLine(br, bl);
        r.drawLine(bl, tl);
    }

    private void drawHotPoints(Renderer r, GraphicalObject go) {
        for (int i = 0; i < go.getNumberOfHotPoints(); i++) {
            Point hp = go.getHotPoint(i);
            int x = hp.getX();
            int y = hp.getY();
            int s = HOT_POINT_HALF_SIZE;
            Point[] sq = new Point[] {
                    new Point(x - s, y - s),
                    new Point(x + s, y - s),
                    new Point(x + s, y + s),
                    new Point(x - s, y + s)
            };
            r.fillPolygon(sq);
        }
    }
}
