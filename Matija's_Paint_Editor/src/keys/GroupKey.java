package keys;

import graphics.GraphicalObject;
import graphics.shapes.CompositeShape;
import model.DocumentModel;
import ui.Canvas;

import java.awt.event.KeyEvent;
import java.util.List;

// Tipka 'G' : iz modela makni sve selektirane i ubaci jedan kompozit s tom djecom.
public class GroupKey extends SelectionKey {

    public GroupKey(Canvas canvas, DocumentModel model) {
        super(canvas, model);
    }

    @Override
    protected boolean handles(int keyCode) {
        return keyCode == KeyEvent.VK_G;
    }

    @Override
    protected void execute(List<GraphicalObject> selected) {
        if (selected.isEmpty()) return;
        // djecu odselektiraj prije pakiranja u kompozit; nakon ungroup-a se ponovno selektiraju.
        for (GraphicalObject go : selected) {
            model.removeGraphicalObject(go);
            go.setSelected(false);
        }
        CompositeShape composite = new CompositeShape(selected);
        model.addGraphicalObject(composite);
        composite.setSelected(true);
    }
}
