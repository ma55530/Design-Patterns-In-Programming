package commands;

import models.Location;
import models.LocationRange;
import models.TextEditorModel;

import java.util.List;

public class DeleteRange implements EditAction{
    private TextEditorModel model;
    private String deletedText;
    private LocationRange locationRange;

    public DeleteRange(TextEditorModel model, LocationRange locationRange){
        this.model = model;
        this.locationRange = locationRange;
    }

    @Override
    public void execute_do() {
        Location start = locationRange.getStart();
        Location end = locationRange.getEnd();

        if (start.compareTo(end) > 0) {
            Location tmp = start;
            start = end;
            end = tmp;
        }

        List<String> lines = model.getLines();

        StringBuilder sb = new StringBuilder();

        for (int i = start.getRow(); i <= end.getRow(); i++) {

            String line = lines.get(i);

            if (i == start.getRow() && i == end.getRow()) {
                sb.append(line, start.getColumn(), end.getColumn());
            }
            else if (i == start.getRow()) {
                sb.append(line.substring(start.getColumn()));
                sb.append("\n");
            }
            else if (i == end.getRow()) {
                sb.append(line.substring(0, end.getColumn()));
            }
            else {
                sb.append(line);
                sb.append("\n");
            }
        }

        deletedText = sb.toString();


        String newLine = lines.get(start.getRow()).substring(0, start.getColumn()) + lines.get(end.getRow()).substring(end.getColumn());

        for (int i = end.getRow(); i > start.getRow(); i--) {
            lines.remove(i);
        }

        lines.set(start.getRow(), newLine);

        model.setCursorLocation(new Location(start.getRow(), start.getColumn()));
        model.setSelectionRange(null);

        model.getUndoManager().push(this); //remember the action
        model.notifyTextObservers();
        model.notifyCursorObservers();
    }

    @Override
    public void execute_undo() {
        model.getUndoManager().lock();
        Location start = locationRange.getStart();

        model.setCursorLocation(start);
        model.insert(deletedText);

        model.getUndoManager().unlock();
    }
}
