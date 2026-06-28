package keys;

import graphics.GraphicalObject;
import model.DocumentModel;
import ui.Canvas;

import java.awt.event.KeyEvent;
import java.util.List;

// Tipka '-' : pomak selektiranih dalje od promatraca (manji Z).
public class DecreaseZKey extends SelectionKey {

    public DecreaseZKey(Canvas canvas, DocumentModel model) {
        super(canvas, model);
    }

    @Override
    protected boolean handles(int keyCode) {
        return keyCode == KeyEvent.VK_MINUS || keyCode == KeyEvent.VK_SUBTRACT;
    }

    @Override
    protected void execute(List<GraphicalObject> selected) {
        selected.sort((a, b) -> model.list().indexOf(a) - model.list().indexOf(b));
        for (GraphicalObject go : selected) {
            model.decreaseZ(go);
        }
    }
}
