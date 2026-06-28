
import models.TextEditorModel;
import view.TextEditor;
import javax.swing.*;

//Design patterns implemented:
// Observer/Promatrac (Clipboard/Undo/Keys/Cursor/Text),
// Command/Naredba (Insert, Delete, etc.),
// Factory/Tvornica (Plugins),
// Singleton/Jedinstveni objekt (UndoManager)
// Strategy (Plugins)
// MVC (TextEditorModel/TextEditor(view)/Keys(controller))
// Iterator (lines)

public class Main {

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            TextEditorModel model = new TextEditorModel();
            TextEditor editor = new TextEditor(model);

            JFrame frame = new JFrame("Text Editor by Matija");

            InitializeEditor.initialize(editor, model, frame);


        });
    }
}
