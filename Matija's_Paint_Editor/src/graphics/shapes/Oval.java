package graphics.shapes;

import geometry.GeometryUtil;
import geometry.Point;
import geometry.Rectangle;
import graphics.GraphicalObject;
import rendering.Renderer;

import java.util.List;
import java.util.Stack;

public class Oval extends AbstractGraphicalObject {


    private static final int PERIMETER_SAMPLES = 2880;

    public Oval() {
        super(new Point[] {new Point(10, 0), new Point(0, 10) });
    }

    public Oval(Point bottom, Point right) {

        super(new Point[] { right, bottom });
    }

    @Override
    public double selectionDistance(Point mousePoint) {
        Point right = hotPoints[0];
        Point bottom = hotPoints[1];

        int cx = bottom.getX();
        int cy = right.getY();
        int a = Math.abs(right.getX() - cx);
        int b = Math.abs(bottom.getY() - cy);

        // degenerirana elipsa: vrati udaljenost od centra
        if (a == 0 || b == 0) {
            return GeometryUtil.distanceFromPoint(new Point(cx, cy), mousePoint);
        }

        // ako je mis unutar elipse, klik je pogodio: udaljenost 0
        double nx = (mousePoint.getX() - cx) / (double) a;
        double ny = (mousePoint.getY() - cy) / (double) b;
        if (nx * nx + ny * ny <= 1.0) return 0.0;

        // izvan elipse: uzorkuj tocke po obodu i vrati minimalnu euklidsku udaljenost
        double min = Double.MAX_VALUE;
        for (int i = 0; i < PERIMETER_SAMPLES; i++) {
            double angle = 2 * Math.PI * i / PERIMETER_SAMPLES;
            int x = (int) Math.round(cx + a * Math.cos(angle));
            int y = (int) Math.round(cy + b * Math.sin(angle));
            double d = GeometryUtil.distanceFromPoint(new Point(x, y), mousePoint);
            if (d < min) min = d;
        }
        return min;
    }

    @Override
    public Rectangle getBoundingBox() {
        Point right = hotPoints[0];
        Point bottom = hotPoints[1];

        int cx = bottom.getX();
        int cy = right.getY();
        int a = Math.abs(right.getX() - cx);
        int b = Math.abs(bottom.getY() - cy);

        return new Rectangle(cx - a, cy - b, 2 * a, 2 * b);
    }

    @Override
    public GraphicalObject duplicate() {
        return new Oval(hotPoints[0], hotPoints[1]);
    }

    @Override
    public String getShapeName() {
        return "Oval";
    }

    // Definira oval preko bounding-box-a od dvije točke (start, end).
    // centar = sredina bbox-a; polu-osi = polovice širine/visine.
    @Override
    public void setSize(Point start, Point end) {
        int cx = (start.getX() + end.getX()) / 2;
        int cy = (start.getY() + end.getY()) / 2;
        int a = Math.abs(end.getX() - start.getX()) / 2;
        int b = Math.abs(end.getY() - start.getY()) / 2;
        setHotPoint(0, new Point(cx + a, cy));  // desni
        setHotPoint(1, new Point(cx, cy + b));  // donji
    }

    @Override
    public void render(Renderer r) {
        Point right = hotPoints[0];
        Point bottom = hotPoints[1];

        int cx = bottom.getX();
        int cy = right.getY();
        int a = Math.abs(right.getX() - cx);
        int b = Math.abs(bottom.getY() - cy);

        // aproksimiraj obod poligonom (Renderer nudi samo drawLine i fillPolygon)
        Point[] pts = new Point[PERIMETER_SAMPLES]; //360 tocaka npr.
        for (int i = 0; i < PERIMETER_SAMPLES; i++) {
            double angle = 2 * Math.PI * i / PERIMETER_SAMPLES;
            int x = (int) Math.round(cx + a * Math.cos(angle));
            int y = (int) Math.round(cy + b * Math.sin(angle));
            pts[i] = new Point(x, y);
        }
        r.fillPolygon(pts);
    }

    @Override
    public String getShapeID() {
        return "@OVAL";
    }

    @Override
    public void load(Stack<GraphicalObject> stack, String data) {
        String[] parts = data.trim().split("\\s+");
        int rx = Integer.parseInt(parts[0]);
        int ry = Integer.parseInt(parts[1]);
        int bx = Integer.parseInt(parts[2]);
        int by = Integer.parseInt(parts[3]);
        // konstruktor je (bottom, right); interno sprema kao hotPoints[0]=right, hotPoints[1]=bottom.
        stack.push(new Oval(new Point(bx, by), new Point(rx, ry)));
    }

    @Override
    public void save(List<String> rows) {
        Point right = hotPoints[0];
        Point bottom = hotPoints[1];
        rows.add("@OVAL " + right.getX() + " " + right.getY() + " " + bottom.getX() + " " + bottom.getY());
    }
}
