package state;

import geometry.Point;
import graphics.GraphicalObject;
import model.DocumentModel;
import rendering.Renderer;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EraserState implements State {

    // koliko blizu objekt treba biti tocki krivulje da racuna kao presjek.
    private static final double ERASER_PROXIMITY = 5.0;

    private final DocumentModel model;
    private final List<Point> eraser = new ArrayList<>();

    public EraserState(DocumentModel model) {
        this.model = model;
    }

    @Override
    public void mouseDown(Point mousePoint, boolean shiftDown, boolean ctrlDown) {
        eraser.clear();
        eraser.add(mousePoint);
    }

    @Override
    public void mouseDragged(Point mousePoint) {
        eraser.add(mousePoint);
    }

    @Override
    public void mouseUp(Point mousePoint, boolean shiftDown, boolean ctrlDown) {
        if (eraser.isEmpty()) {
            eraser.clear();
            return;
        }
        eraser.add(mousePoint);
        eraseIntersecting();
        eraser.clear();
    }

    private void eraseIntersecting() {
        Set<GraphicalObject> toDelete = new HashSet<>();
        for (Point p : eraser) {
            for (GraphicalObject o : model.list()) {
                if (o.selectionDistance(p) < ERASER_PROXIMITY) {
                    toDelete.add(o);
                }
            }
        }
        for (GraphicalObject o : toDelete) {
            model.removeGraphicalObject(o);
        }
    }

    @Override public void keyPressed(int keyCode) {}

    @Override
    public void afterDraw(Renderer r, GraphicalObject go) {}

    @Override
    public void afterDraw(Renderer r) {
        for (int i = 1; i < eraser.size(); i++) {
            r.drawLine(eraser.get(i - 1), eraser.get(i));
        }
    }

    @Override
    public void onLeaving() {
        eraser.clear();
    }

    @Override
    public String getStateName() {
        return "brisalo";
    }
}
