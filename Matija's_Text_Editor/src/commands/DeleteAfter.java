package commands;

import models.Location;
import models.TextEditorModel;

import java.util.List;

public class DeleteAfter implements EditAction{

    private TextEditorModel model;
    private char deletedChar;

    public DeleteAfter(TextEditorModel model){
        this.model = model;
    }

    @Override
    public void execute_do() {
        List<String> lines = model.getLines();
        int row = model.getCursorLocation().getRow();
        int column = model.getCursorLocation().getColumn();

        String line = lines.get(row);
        if(column < line.length()){

            deletedChar = line.charAt(column);

            String newLine = line.substring(0, column) + line.substring(column + 1);
            lines.set(row, newLine);

        }
        else if (row < lines.size() - 1){ //from the newLine!
            String nextLine = lines.get(row + 1);

            String merged = line + nextLine;

            lines.set(row, merged);
            lines.remove(row + 1);

            deletedChar = '\n';
        }

        model.getUndoManager().push(this);
        model.notifyCursorObservers();
        model.notifyTextObservers();
    }

    @Override
    public void execute_undo() {
        model.getUndoManager().lock();
        model.insert(deletedChar);
        model.getUndoManager().unlock();
    }
}
