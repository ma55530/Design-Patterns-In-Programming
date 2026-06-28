package ui;

import graphics.GraphicalObject;
import model.DocumentModel;
import model.DocumentModelListener;
import rendering.G2DRendererImpl;
import rendering.Renderer;

import javax.swing.JComponent;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class Canvas extends JComponent implements DocumentModelListener {

    private final DocumentModel model;
    private final GUI gui;

    public Canvas(DocumentModel model, GUI gui) {
        this.model = model;
        this.gui = gui;
        this.model.addDocumentModelListener(this);
        setFocusable(true);
    }

    @Override
    public void documentChange() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        Renderer r = new G2DRendererImpl(g2d);
        for (GraphicalObject o : model.list()) {
            o.render(r);
            gui.getCurrentState().afterDraw(r, o);
        }
        gui.getCurrentState().afterDraw(r);
    }
}
