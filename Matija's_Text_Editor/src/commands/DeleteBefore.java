package commands;

import models.Location;
import models.TextEditorModel;

import java.util.List;

public class DeleteBefore implements EditAction{

    private TextEditorModel model;
    private char deletedChar;

    public DeleteBefore(TextEditorModel model){
        this.model = model;
    }

    @Override
    public void execute_do() {
        List<String> lines = model.getLines();
        Location cursorLocation = model.getCursorLocation();

        int row = cursorLocation.getRow();
        int col = cursorLocation.getColumn();

        if (row == 0 && col == 0) return;

        if (col > 0) {

            String line = lines.get(row);
            deletedChar = line.charAt(col - 1);
            lines.set(row, line.substring(0, col - 1) + line.substring(col));

            model.setCursorLocation(new Location(row, col - 1));
        }
        else { //if we're in an empty row

            String prev = lines.get(row - 1);
            String current = lines.get(row);

            deletedChar = '\n';

            lines.set(row - 1, prev + current);
            lines.remove(row);

            model.setCursorLocation(new Location(row - 1, prev.length()));
        }

        model.getUndoManager().push(this); //remember the action
        model.notifyTextObservers();
        model.notifyCursorObservers();
    }

    @Override
    public void execute_undo() {
        model.getUndoManager().lock();
        model.insert(deletedChar);
        model.getUndoManager().unlock();
    }
}
