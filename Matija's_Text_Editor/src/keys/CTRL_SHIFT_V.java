package keys;

import models.TextEditorModel;
import view.TextEditor;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class CTRL_SHIFT_V implements KeyListener {
    TextEditor textEditor;

    public CTRL_SHIFT_V(TextEditor view){
        this.textEditor = view;
        textEditor.addKeyListener(this);

    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override public void keyPressed(KeyEvent e) {
        if (e.isMetaDown() && e.isShiftDown() && e.getKeyCode() == KeyEvent.VK_V) {
            TextEditorModel model = textEditor.getModel();

            if(!model.getClipboard().isEmpty()){
                String text = model.getClipboard().pop();

                if (text != null) {
                    model.insert(text);
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

}
