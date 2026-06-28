package keys;

import model.DocumentModel;
import ui.Canvas;

import java.awt.event.KeyEvent;

public class MoveUpKey extends MoveKey {

    public MoveUpKey(Canvas canvas, DocumentModel model) {
        super(canvas, model);
    }

    @Override protected int keyCode() {
        return KeyEvent.VK_UP;
    }
    @Override protected int dx() {
        return 0;
    }
    @Override protected int dy() {
        return -1;
    }
}
