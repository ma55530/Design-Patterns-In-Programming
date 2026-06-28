package rendering;

import geometry.Point;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class SVGRendererImpl implements Renderer {

    private final List<String> lines = new ArrayList<>();
    private final String fileName;

    public SVGRendererImpl(String fileName) {
        this.fileName = fileName;
        lines.add("<svg xmlns=\"http://www.w3.org/2000/svg\" version=\"1.1\">");
    }

    public void close() throws IOException {
        lines.add("</svg>");

        try (BufferedWriter w = Files.newBufferedWriter(Paths.get(fileName))) {
            for (String line : lines) {
                w.write(line);
                w.newLine();
            }
        }
    }

    @Override
    public void drawLine(Point s, Point e) {
        lines.add(String.format(
                "<line x1=\"%d\" y1=\"%d\" x2=\"%d\" y2=\"%d\" style=\"stroke:blue;\" />",
                s.getX(), s.getY(), e.getX(), e.getY()));
    }

    @Override
    public void fillPolygon(Point[] points) {
        StringBuilder pts = new StringBuilder();
        for (int i = 0; i < points.length; i++) {
            if (i > 0) {
                pts.append(" ");
            }
            pts.append(points[i].getX()).append(",").append(points[i].getY());
        }
        lines.add(String.format(
                "<polygon points=\"%s\" style=\"stroke:red;fill:blue;\" />",
                pts.toString()));
    }
}
