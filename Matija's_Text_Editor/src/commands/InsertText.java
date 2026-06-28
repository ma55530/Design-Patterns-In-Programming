package commands;

import models.Location;
import models.LocationRange;
import models.TextEditorModel;

import java.util.ArrayList;
import java.util.List;

public class InsertText implements EditAction{

    private TextEditorModel model;
    private LocationRange r;
    private String text;

    public InsertText(TextEditorModel model, String text){
        this.model = model;
        this.text = text;
    }


    @Override
    public void execute_do() {
        List<String> parts = new ArrayList<>(List.of(text.split("\n", -1)));


        if (model.getSelectionRange() != null) {
            model.deleteRange(model.getSelectionRange());
        }

        Location startingLocation = model.getCursorLocation().copy();

        int row = startingLocation.getRow();
        int column = startingLocation.getColumn();

        List<String> lines = model.getLines();
        String line = lines.get(row);
        String before = line.substring(0, column);
        String after  = line.substring(column);

        parts.set(0, before + parts.get(0));// merge with text before cursor
        parts.set(parts.size() - 1, parts.get(parts.size() - 1) + after); //merge with after

        // Replace current line and insert any extra lines
        lines.set(row, parts.get(0));
        for (int i = 1; i < parts.size(); i++) {
            lines.add(row + i, parts.get(i));
        }

        // set cursor to end of inserted text
        int newRow = row + parts.size() - 1;
        int newCol = parts.get(parts.size() - 1).length() - after.length();

        Location endingLocation = new Location(newRow, newCol);
        r = new LocationRange(startingLocation, endingLocation);
        model.setCursorLocation(endingLocation);

        model.getUndoManager().push(this); //remember the action
        model.notifyTextObservers();
        model.notifyCursorObservers();
    }

    @Override
    public void execute_undo() {
        model.getUndoManager().lock();
        model.deleteRange(r);
        model.getUndoManager().unlock();
    }
}