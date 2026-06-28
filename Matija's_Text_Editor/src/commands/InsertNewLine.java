package commands;

import models.Location;
import models.TextEditorModel;

import java.util.List;

public class InsertNewLine implements EditAction{

    private TextEditorModel model;

    public InsertNewLine(TextEditorModel model){
        this.model = model;
    }


    @Override
    public void execute_do() {
        List<String> lines = model.getLines();
        Location cursorLocation = model.getCursorLocation();
        int row = cursorLocation.getRow();
        int column = cursorLocation.getColumn();

        if (model.getSelectionRange() != null) { // reset
            model.deleteRange(model.getSelectionRange());
        }

        String line = lines.get(row);

        String first = line.substring(0, column);
        String second = line.substring(column);

        lines.set(row, first);
        lines.add(row+1, second);

        model.setCursorLocation(new Location(row+1, 0)); //update cursor

        model.getUndoManager().push(this); //remember the action
        model.notifyTextObservers();
        model.notifyCursorObservers();
    }

    @Override
    public void execute_undo() {
        model.getUndoManager().lock();
        model.deleteBefore();
        model.getUndoManager().unlock();
    }
}
