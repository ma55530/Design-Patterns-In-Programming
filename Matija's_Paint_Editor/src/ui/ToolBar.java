package ui;

import graphics.GraphicalObject;
import graphics.shapes.CompositeShape;
import model.DocumentModel;
import rendering.SVGRendererImpl;
import state.AddShapeState;
import state.EraserState;
import state.SelectShapeState;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JToolBar;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class ToolBar extends JToolBar {

    public ToolBar(GUI gui, DocumentModel model, List<GraphicalObject> prototypes) {
        setFloatable(true);


        //for every prototype make a button and for clicking it go into the state of adding that shape
        for (GraphicalObject prototype : prototypes) {
            JButton button = new JButton(prototype.getShapeName());
            button.addActionListener(e -> gui.setCurrentState(new AddShapeState(model, prototype)));
            add(button);
        }

        addSeparator(); //visually nice

        JButton select = new JButton("Selektiraj");
        select.addActionListener(e -> gui.setCurrentState(new SelectShapeState(model)));
        add(select);

        JButton eraser = new JButton("Brisalo");
        eraser.addActionListener(e -> gui.setCurrentState(new EraserState(model)));
        add(eraser);

        addSeparator();

        JButton svg = new JButton("SVG Export");
        svg.addActionListener(e -> exportSvg(gui, model));
        add(svg);

        JButton save = new JButton("Pohrani");
        save.addActionListener(e -> saveNative(gui, model));
        add(save);

        JButton load = new JButton("Ucitaj");
        load.addActionListener(e -> loadNative(gui, model, prototypes));
        add(load);
    }

    private void exportSvg(GUI gui, DocumentModel model) {
        JFileChooser fc = new JFileChooser();
        if (fc.showSaveDialog(gui) != JFileChooser.APPROVE_OPTION) return;

        String fileName = fc.getSelectedFile().getAbsolutePath();
        if (!fileName.toLowerCase().endsWith(".svg")) fileName += ".svg";

        SVGRendererImpl r = new SVGRendererImpl(fileName);
        for (GraphicalObject o : model.list()) {
            o.render(r);
        }
        try {
            r.close();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(gui,
                    "Greska pri spremanju: " + ex.getMessage(),
                    "SVG export", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveNative(GUI gui, DocumentModel model) {
        JFileChooser fc = new JFileChooser();
        if (fc.showSaveDialog(gui) != JFileChooser.APPROVE_OPTION) return;
        String fileName = fc.getSelectedFile().getAbsolutePath();

        List<String> rows = new ArrayList<>();
        for (GraphicalObject o : model.list()) {
            o.save(rows);
        }
        try {
            Files.write(Paths.get(fileName), rows);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(gui,
                    "Greska pri pohrani: " + ex.getMessage(),
                    "Pohrana", JOptionPane.ERROR_MESSAGE);
        }
    }

    //ovo je nasa tvornica!!
    private void loadNative(GUI gui, DocumentModel model, List<GraphicalObject> prototypes) {
        JFileChooser fc = new JFileChooser();
        if (fc.showOpenDialog(gui) != JFileChooser.APPROVE_OPTION) return;
        String fileName = fc.getSelectedFile().getAbsolutePath();

        // tvornica: id (npr. "@LINE") -> prototip koji zna load-ati svoju vrstu.
        Map<String, GraphicalObject> protoMap = new HashMap<>();
        for (GraphicalObject p : prototypes) protoMap.put(p.getShapeID(), p);
        protoMap.put("@COMP", new CompositeShape(Collections.emptyList()));

        Stack<GraphicalObject> stack = new Stack<>();
        try {
            List<String> rows = Files.readAllLines(Paths.get(fileName));
            for (String row : rows) {
                if (row.isBlank()) continue;
                int sp = row.indexOf(' ');
                String id = (sp >= 0) ? row.substring(0, sp) : row;
                String data = (sp >= 0) ? row.substring(sp + 1) : "";
                GraphicalObject proto = protoMap.get(id);
                if (proto == null) continue;
                proto.load(stack, data);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(gui, "Greska pri ucitavanju: " + ex.getMessage(), "Ucitavanje", JOptionPane.ERROR_MESSAGE);
            return;
        }

        model.clear();
        for (GraphicalObject o : stack) {
            model.addGraphicalObject(o);
        }
    }
}
