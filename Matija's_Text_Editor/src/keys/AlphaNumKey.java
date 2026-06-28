package keys;

import models.TextEditorModel;
import view.TextEditor;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class AlphaNumKey implements KeyListener {
    private TextEditor editor;

    public AlphaNumKey(TextEditor editor) {
        this.editor = editor;
        editor.addKeyListener(this);
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        char c = e.getKeyChar();
        TextEditorModel model = editor.getModel();
        if(e.getKeyCode() == KeyEvent.VK_ENTER){
            model.insertNewLine();
        }
        //filters out misc chars
        if (Character.isDefined(c) && !Character.isISOControl(c) && !e.isMetaDown()) {
            model.insert(c);
        }


    }

    @Override
    public void keyReleased(KeyEvent e) {}
}
