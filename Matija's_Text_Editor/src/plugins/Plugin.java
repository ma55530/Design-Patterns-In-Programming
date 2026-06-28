package plugins;

import models.ClipboardStack;
import models.TextEditorModel;
import models.UndoManager;

public interface Plugin {
    String getName(); // ime plugina (za izbornicku stavku)
    String getDescription(); // kratki opis
    void execute(TextEditorModel model, UndoManager undoManager, ClipboardStack clipboardStack);
}
