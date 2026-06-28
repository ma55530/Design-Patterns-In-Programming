package keys;

import model.DocumentModel;
import ui.Canvas;

import java.awt.event.KeyEvent;

public class MoveLeftKey extends MoveKey {

    public MoveLeftKey(Canvas canvas, DocumentModel model) {
        super(canvas, model);
    }

    @Override protected int keyCode() {
        return KeyEvent.VK_LEFT;
    }
    @Override protected int dx() {
        return -1;
    }
    @Override protected int dy() {
        return 0;
    }
}
