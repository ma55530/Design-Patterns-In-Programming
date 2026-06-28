package commands;

import models.Location;
import models.LocationRange;
import models.TextEditorModel;

import java.util.List;

public class InsertChar implements EditAction{

    private TextEditorModel model;
    private char c;

    public InsertChar(TextEditorModel model, char c){
        this.model = model;
        this.c = c;
    }

    @Override
    public void execute_do() {
        List<String> lines = model.getLines();
        Location cursorLocation = model.getCursorLocation();
        int row = cursorLocation.getRow();
        int column = cursorLocation.getColumn();

        // if we have selected something, delete that and insert the char
        LocationRange selected = model.getSelectionRange();
        if(selected != null){
            model.deleteRange(selected);
            model.setSelectionRange(null);
        }

        String line = lines.get(row); //gets the current line where the cursor is at
        String newLine = line.substring(0, column) + c + line.substring(column);

        lines.set(row, newLine);
        model.setCursorLocation(new Location(row, column + 1)); //update cursor

        model.setSelectionRange(null); //reset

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
