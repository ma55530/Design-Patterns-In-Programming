package graphics.shapes;

import geometry.GeometryUtil;
import geometry.Point;
import geometry.Rectangle;
import graphics.GraphicalObject;
import rendering.Renderer;

import java.util.List;
import java.util.Stack;

public class LineSegment extends AbstractGraphicalObject {

    public LineSegment() {
        super(new Point[] { new Point(0, 0), new Point(10, 0) });
    }

    public LineSegment(Point start, Point end) {
        super(new Point[] { start, end });
    }

    @Override
    public double selectionDistance(Point mousePoint) {
        return GeometryUtil.distanceFromLineSegment(hotPoints[0], hotPoints[1], mousePoint);
    }

    @Override
    public Rectangle getBoundingBox() {
        Point s = hotPoints[0];
        Point e = hotPoints[1];

        //uzmi nizu tocku
        int x = Math.min(s.getX(), e.getX());
        int y = Math.min(s.getY(), e.getY());
        int width = Math.abs(e.getX() - s.getX());
        int height = Math.abs(e.getY() - s.getY());

        return new Rectangle(x, y, width, height);
    }

    @Override
    public GraphicalObject duplicate() {
        return new LineSegment(hotPoints[0], hotPoints[1]);
    }

    @Override
    public String getShapeName() {
        return "Linija";
    }

    @Override
    public void setSize(Point start, Point end) {
        setHotPoint(0, start);
        setHotPoint(1, end);
    }

    @Override
    public void render(Renderer r) {
        r.drawLine(hotPoints[0], hotPoints[1]);
    }

    @Override
    public String getShapeID() {
        return "@LINE";
    }

    @Override
    public void load(Stack<GraphicalObject> stack, String data) {
        String[] parts = data.trim().split("\\s+");
        int x1 = Integer.parseInt(parts[0]);
        int y1 = Integer.parseInt(parts[1]);
        int x2 = Integer.parseInt(parts[2]);
        int y2 = Integer.parseInt(parts[3]);
        stack.push(new LineSegment(new Point(x1, y1), new Point(x2, y2)));
    }

    @Override
    public void save(List<String> rows) {
        Point s = hotPoints[0];
        Point e = hotPoints[1];
        rows.add("@LINE " + s.getX() + " " + s.getY() + " " + e.getX() + " " + e.getY());
    }
}
