package keys;

import model.DocumentModel;
import ui.Canvas;

import java.awt.event.KeyEvent;

public class MoveDownKey extends MoveKey {

    public MoveDownKey(Canvas canvas, DocumentModel model) {
        super(canvas, model);
    }

    @Override protected int keyCode() {
        return KeyEvent.VK_DOWN;
    }
    @Override protected int dx() {
        return 0;
    }
    @Override protected int dy() {
        return 1;
    }
}
