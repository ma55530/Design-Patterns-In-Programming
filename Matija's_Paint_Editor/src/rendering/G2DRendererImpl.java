package rendering;

import geometry.Point;

import java.awt.Color;
import java.awt.Graphics2D;

public class G2DRendererImpl implements Renderer {

    private Graphics2D g2d;

    public G2DRendererImpl(Graphics2D g2d) {
        this.g2d = g2d;
    }

    @Override
    public void drawLine(Point s, Point e) {
        // Postavi boju na plavu
        g2d.setColor(Color.BLUE);
        // Nacrtaj linijski segment od S do E
        g2d.drawLine(s.getX(), s.getY(), e.getX(), e.getY());
    }

    @Override
    public void fillPolygon(Point[] points) {
        int n = points.length;
        int[] xs = new int[n];
        int[] ys = new int[n];
        for (int i = 0; i < n; i++) {
            xs[i] = points[i].getX();
            ys[i] = points[i].getY();
        }
        // Postavi boju na plavu
        g2d.setColor(Color.BLUE);
        // Popuni poligon definiran danim točkama
        g2d.fillPolygon(xs, ys, n);
        // Postavi boju na crvenu
        g2d.setColor(Color.RED);
        // Nacrtaj rub poligona definiranog danim točkama
        g2d.drawPolygon(xs, ys, n);
    }
    
}
