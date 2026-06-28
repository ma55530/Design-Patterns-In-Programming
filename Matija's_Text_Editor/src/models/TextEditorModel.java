package models;

import commands.*;
import observers.CursorObserver;
import observers.TextObserver;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TextEditorModel{

    private List<String> lines; //list of text rows
    private LocationRange selectionRange;
    private Location selectionStart;

    private Location cursorLocation;
    private List<CursorObserver> cursorObservers = new ArrayList<>();
    private List<TextObserver> textObservers = new ArrayList<>();
    private ClipboardStack clipboard = new ClipboardStack();
    private UndoManager undoManager = UndoManager.getInstance();

    public TextEditorModel(){
        String line = "";
        lines = new ArrayList<>();
        lines.add(line);

        cursorLocation = new Location(0, 0);
        selectionRange = null;
    }

    public TextEditorModel(String startText){
        lines = new ArrayList<>(List.of(startText.split("\n")));

        cursorLocation = new Location(0, 0);
        selectionRange = null;
    }

    public Iterator<String> allLines(){
        return lines.iterator();
    }

    public Iterator<String> linesRange(int index1, int index2){
        List<String> includedLines = lines.subList(index1, index2);
        return includedLines.iterator();
    }

    public List<String> getLines() {
        return lines;
    }
    public void setLines(List<String> lines) { this.lines = lines;}
    public void addCursorObserver(CursorObserver c){
        cursorObservers.add(c);
    }
    public void removeCursorObserver(CursorObserver c){
        cursorObservers.remove(c);
    }
    public void addTextObserver(TextObserver t){
        textObservers.add(t);
    }
    public void removeTextObserver(TextObserver t){
        textObservers.remove(t);
    }

    public void notifyCursorObservers(){
        for(CursorObserver c : cursorObservers){
            c.updateCursorLocation(cursorLocation);
        }
    }

    public void notifyTextObservers(){
        for(TextObserver t : textObservers){
            t.updateText();
        }
    }

    public void insert(char c){
        EditAction insertChar = new InsertChar(this, c);
        insertChar.execute_do();
    }

    public void insertNewLine(){
        EditAction insertNewLine = new InsertNewLine(this);
        insertNewLine.execute_do();
    }

    public void insert(String text){
        EditAction insertText = new InsertText(this, text);
        insertText.execute_do();
    }

    public void deleteBefore(){
        if (selectionRange != null) { //if we selected something, delete that
            EditAction deleteRange = new DeleteRange(this, selectionRange);
            deleteRange.execute_do();
            return;
        }
        EditAction deleteBefore = new DeleteBefore(this);
        deleteBefore.execute_do();
    }

    public void deleteAfter(){
        EditAction deleteAfter = new DeleteAfter(this);
        deleteAfter.execute_do();
    }

    public void deleteRange(LocationRange r){
        Location start = r.getStart();
        Location end = r.getEnd();

        if (start.compareTo(end) > 0) {
            Location tmp = start;
            start = end;
            end = tmp;
        }

        int startRow = start.getRow(), startCol = start.getColumn();
        int endRow   = end.getRow(),   endCol   = end.getColumn();

        String newLine = lines.get(startRow).substring(0, startCol)
                + lines.get(endRow).substring(endCol);

        for (int i = endRow; i > startRow; i--) lines.remove(i);
        lines.set(startRow, newLine);

        cursorLocation = new Location(startRow, startCol);
        selectionRange = null;

        notifyCursorObservers();
        notifyTextObservers();
    }

    public void moveCursorLeft(){
        int row = cursorLocation.getRow();
        int column = cursorLocation.getColumn();

        if(column > 0){
            cursorLocation = new Location(row, column - 1);
        }
        else if(row > 0 ){
            int prevRow = row - 1;
            cursorLocation = new Location(prevRow, lines.get(prevRow).length());
        }
        notifyCursorObservers();
    }

    public void moveCursorRight() {
        int row = cursorLocation.getRow();
        int col = cursorLocation.getColumn();

        if (col < lines.get(row).length()) {
            cursorLocation = new Location(row, col + 1);
        } else if (row < lines.size() - 1) {
            cursorLocation = new Location(row + 1, 0);
        }
        notifyCursorObservers();
    }

    public void moveCursorUp() {
        int row = cursorLocation.getRow();
        if (row > 0) {
            int newRow = row - 1;
            int newCol = Math.min(cursorLocation.getColumn(), lines.get(newRow).length());
            cursorLocation = new Location(newRow, newCol);
        }
        notifyCursorObservers();
    }

    public void moveCursorDown() {
        int row = cursorLocation.getRow();
        if (row < lines.size() - 1) {
            int newRow = row + 1;
            int newCol = Math.min(cursorLocation.getColumn(), lines.get(newRow).length());
            cursorLocation = new Location(newRow, newCol);
        }
        notifyCursorObservers();
    }


    public Location getCursorLocation() {
        return cursorLocation;
    }
    public void setCursorLocation(Location cursorLocation){ this.cursorLocation = cursorLocation; }
    public LocationRange getSelectionRange() {
        return selectionRange;
    }
    public void setSelectionRange(LocationRange selectionRange) {
        this.selectionRange = selectionRange;
        if (selectionRange == null) {
            this.selectionStart = null;
        }
    }

    public Location getSelectionStart() {
        return selectionStart;
    }
    public void setSelectionStart(Location start) {
        this.selectionStart = start;
    }


    public ClipboardStack getClipboard(){
        return this.clipboard;
    }

    public UndoManager getUndoManager(){ return this.undoManager;}

    //gets the selected text as String from startingLocation of cursor to endingLocation of cursor
    public String getSelectedText() {

        if (selectionRange == null) return "";

        Location start = selectionRange.getStart();
        Location end = selectionRange.getEnd();

        if (start.compareTo(end) > 0) {
            Location tmp = start;
            start = end;
            end = tmp;
        }

        StringBuilder sb = new StringBuilder();

        for (int row = start.getRow(); row <= end.getRow(); row++) {

            String line = lines.get(row);

            if (row == start.getRow() && row == end.getRow()) {

                sb.append(line, start.getColumn(), end.getColumn());
            }

            else if (row == start.getRow()) {
                sb.append(line.substring(start.getColumn()));
                sb.append("\n");
            }

            else if (row == end.getRow()) {
                sb.append(line.substring(0, end.getColumn()));
            }

            else {
                sb.append(line);
                sb.append("\n");
            }
        }

        return sb.toString();
    }

    //selectsAll text -> Ctrl A
    public void selectAll() {

        if (lines.isEmpty()) return;

        int lastRow = lines.size() - 1;
        int lastCol = lines.get(lastRow).length();

        // nothing to select in an empty document
        if (lastRow == 0 && lastCol == 0) {
            selectionRange = null;
            notifyTextObservers();
            return;
        }

        Location start = new Location(0, 0);
        Location end = new Location(lastRow, lastCol);

        selectionStart = start.copy();
        selectionRange = new LocationRange(start, end);
        cursorLocation = end.copy();

        notifyCursorObservers();
        notifyTextObservers();
    }
}
