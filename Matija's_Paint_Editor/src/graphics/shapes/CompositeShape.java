package graphics.shapes;

import geometry.Point;
import geometry.Rectangle;
import graphics.GraphicalObject;
import rendering.Renderer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class CompositeShape extends AbstractGraphicalObject {

    private final List<GraphicalObject> children;

    public CompositeShape(List<GraphicalObject> children) {
        super(new Point[0]);
        this.children = new ArrayList<>(children);
    }

    public List<GraphicalObject> getChildren() {
        return children;
    }

    @Override
    public void translate(Point delta) { // move
        for (GraphicalObject child : children) {
            child.translate(delta);
        }
        notifyListeners();
    }

    @Override
    public Rectangle getBoundingBox() {
        if (children.isEmpty()) return new Rectangle(0, 0, 0, 0);
        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
        for (GraphicalObject child : children) {
            Rectangle b = child.getBoundingBox();
            minX = Math.min(minX, b.getX());
            minY = Math.min(minY, b.getY());
            maxX = Math.max(maxX, b.getX() + b.getWidth());
            maxY = Math.max(maxY, b.getY() + b.getHeight());
        }
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }

    @Override
    public double selectionDistance(Point mousePoint) {
        double min = Double.MAX_VALUE;
        for (GraphicalObject child : children) {
            double currDist = child.selectionDistance(mousePoint);
            if (currDist < min) {
                min = currDist;
            }
        }
        return min;
    }

    @Override
    public void render(Renderer r) {
        for (GraphicalObject child : children) {
            child.render(r);
        }
    }

    @Override
    public GraphicalObject duplicate() {
        List<GraphicalObject> copies = new ArrayList<>();
        for (GraphicalObject child : children) {
            copies.add(child.duplicate());
        }
        return new CompositeShape(copies);
    }

    @Override
    public String getShapeName() {
        return "Kompozit";
    }

    @Override
    public void setSize(Point start, Point end) {
        // kompozit nema hot-pointe; resize se odvija nad pojedinacnim djecom.
    }

    @Override
    public String getShapeID() {
        return "@COMP";
    }

    @Override
    public void load(Stack<GraphicalObject> stack, String data) {
        int n = Integer.parseInt(data.trim());
        List<GraphicalObject> popped = new ArrayList<>();
        // pop n puta i prepend cuva izvorni redoslijed djece.
        for (int i = 0; i < n; i++) {
            popped.add(0, stack.pop());
        }
        stack.push(new CompositeShape(popped));
    }

    @Override
    public void save(List<String> rows) {
        // prvo upisi djecu, pa svoj header s brojem djece (pa kompozit zna koliko popped iz stoga pri load-u).
        for (GraphicalObject child : children) {
            child.save(rows);
        }
        rows.add("@COMP " + children.size());
    }
}
