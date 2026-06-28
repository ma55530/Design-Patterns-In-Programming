package state;

import geometry.Point;
import graphics.GraphicalObject;
import model.DocumentModel;
import rendering.Renderer;

public class AddShapeState implements State {

    private GraphicalObject prototype;
    private DocumentModel model;

    // pamti se prva klik-pozicija (startPoint) i oblik koji se trenutno crta,
    // da bi mouseDragged mogao raditi setSize(start, current).
    private Point startPoint;
    private GraphicalObject currentShape;

    public AddShapeState(DocumentModel model, GraphicalObject prototype) {
        this.model = model;
        this.prototype = prototype;
    }

    @Override
    public void mouseDown(Point mousePoint, boolean shiftDown, boolean ctrlDown) {
        // translate ide prije addGraphicalObject da bi se lik vec pojavio na
        // poziciji klika; ako korisnik ne povuce mis, default velicina ostaje.
        GraphicalObject copy = prototype.duplicate();
        copy.translate(mousePoint);
        model.addGraphicalObject(copy);

        startPoint = mousePoint;
        currentShape = copy;
    }

    @Override
    public void mouseDragged(Point mousePoint) {
        if (currentShape != null) {
            currentShape.setSize(startPoint, mousePoint);
        }
    }

    @Override
    public void keyPressed(int keyCode) {

    }

    @Override
    public void afterDraw(Renderer r, GraphicalObject go) {

    }

    @Override
    public void afterDraw(Renderer r) {

    }

    @Override
    public void onLeaving() {

    }

    @Override
    public void mouseUp(Point mousePoint, boolean shiftDown, boolean ctrlDown) {
        startPoint = null;
        currentShape = null;
    }


    @Override
    public String getStateName() {
        return prototype.getShapeName();
    }
}
