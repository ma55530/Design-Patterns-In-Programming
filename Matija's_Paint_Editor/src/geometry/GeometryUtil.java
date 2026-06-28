package geometry;

public class GeometryUtil {

    public static double distanceFromPoint(Point point1, Point point2) {
        int dx = point1.getX() - point2.getX();
        int dy = point1.getY() - point2.getY();

        return Math.sqrt(dx * dx + dy * dy);
    }

    public static double distanceFromLineSegment(Point s, Point e, Point p) {

        double sx = s.getX();
        double sy = s.getY();

        double ex = e.getX();
        double ey = e.getY();

        double px = p.getX();
        double py = p.getY();

        double dx = ex - sx;
        double dy = ey - sy;

        // ako segment nema duljinu, tretiramo ga kao jednu tocku
        if (dx == 0 && dy == 0) {
            return distanceFromPoint(s, p);
        }

        // projekcija tocke P na pravac S-E
        double t = ((px - sx) * dx + (py - sy) * dy) / (dx * dx + dy * dy);

        // projekcija je prije pocetka segmenta
        if (t < 0) {
            return distanceFromPoint(p, s);
        }

        // projekcija je iza kraja segmenta
        if (t > 1) {
            return distanceFromPoint(p, e);
        }

        // projekcija se nalazi na samom segmentu
        double projX = sx + t * dx;
        double projY = sy + t * dy;

        double distX = px - projX;
        double distY = py - projY;

        // udaljenost od tocke P do najblize tocke na segmentu
        return Math.sqrt(distX * distX + distY * distY);
    }
}
