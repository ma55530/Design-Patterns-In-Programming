package keys;

import models.Location;
import models.LocationRange;
import models.TextEditorModel;
import view.TextEditor;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class RightKey implements KeyListener {
    private TextEditor editor;
    public RightKey(TextEditor editor) {
        this.editor = editor;

        editor.addKeyListener(this);
        editor.setFocusable(true);
        editor.requestFocusInWindow();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            TextEditorModel model = editor.getModel();

            if (e.isShiftDown()) {

                if (model.getSelectionStart() == null) {
                    model.setSelectionStart(model.getCursorLocation().copy());
                }

                model.moveCursorRight();

                Location current = model.getCursorLocation().copy();
                model.setSelectionRange(new LocationRange(model.getSelectionStart(), current));

            } else {
                model.moveCursorRight();
                model.setSelectionRange(null);
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
}
