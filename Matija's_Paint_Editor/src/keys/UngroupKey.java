package keys;

import graphics.GraphicalObject;
import graphics.shapes.CompositeShape;
import model.DocumentModel;
import ui.Canvas;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

// Tipka 'U' : ako je selektiran tocno jedan kompozit, razlozi ga natrag na djecu
// (i ostavi djecu selektiranu, tako da 'G' odmah moze ponovno zapakirati).
public class UngroupKey extends SelectionKey {

    public UngroupKey(Canvas canvas, DocumentModel model) {
        super(canvas, model);
    }

    @Override
    protected boolean handles(int keyCode) {
        return keyCode == KeyEvent.VK_U;
    }

    @Override
    protected void execute(List<GraphicalObject> selected) {
        if (selected.size() != 1) return;
        GraphicalObject only = selected.get(0);
        if (!(only instanceof CompositeShape)) return;

        CompositeShape comp = (CompositeShape) only;
        List<GraphicalObject> children = new ArrayList<>(comp.getChildren());
        model.removeGraphicalObject(comp);
        for (GraphicalObject child : children) {
            model.addGraphicalObject(child);
            child.setSelected(true);
        }
    }
}
