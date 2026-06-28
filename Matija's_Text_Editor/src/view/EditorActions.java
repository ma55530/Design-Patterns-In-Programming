package view;

import commands.DeleteRange;
import models.ClipboardStack;
import models.Location;
import models.LocationRange;
import models.TextEditorModel;
import models.UndoManager;
import observers.ClipboardObserver;
import observers.CursorObserver;
import observers.TextObserver;
import observers.UndoManagerObserver;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.List;


public class EditorActions {

    public final Action undo;
    public final Action redo;
    public final Action cut;
    public final Action copy;
    public final Action paste;
    public final Action pasteAndTake;
    public final Action deleteSelection;
    public final Action clearDocument;
    public final Action moveToStart;
    public final Action moveToEnd;

    //wires the swing Abstract actions to listen to the text editor and enable/disable them based on other objects
    public EditorActions(TextEditor editor) {
        TextEditorModel model = editor.getModel();
        UndoManager undoMgr = model.getUndoManager();
        ClipboardStack clip = model.getClipboard();

        undo = new AbstractAction("Undo") {
            @Override public void actionPerformed(ActionEvent e) {undoMgr.undo();}
        };

        redo = new AbstractAction("Redo") {
            @Override public void actionPerformed(ActionEvent e) {
                undoMgr.redo();
            }
        };

        cut = new AbstractAction("Cut") {
            @Override public void actionPerformed(ActionEvent e) {
                String text = model.getSelectedText();
                if (!text.isEmpty()) {
                    clip.push(text);
                    new DeleteRange(model, model.getSelectionRange()).execute_do();
                }
            }
        };

        copy = new AbstractAction("Copy") {
            @Override public void actionPerformed(ActionEvent e) {
                String text = model.getSelectedText();
                if (!text.isEmpty()) clip.push(text);
                editor.requestFocusInWindow();
            }
        };

        paste = new AbstractAction("Paste") {
            @Override public void actionPerformed(ActionEvent e) {
                if (!clip.isEmpty()) {
                    String text = clip.peek();
                    if (text != null) model.insert(text);
                }
            }
        };

        pasteAndTake = new AbstractAction("Paste and Take") {
            @Override public void actionPerformed(ActionEvent e) {
                if (!clip.isEmpty()) {
                    String text = clip.pop();
                    if (text != null) model.insert(text);
                }
            }
        };

        deleteSelection = new AbstractAction("Delete selection") {
            @Override public void actionPerformed(ActionEvent e) {
                if (model.getSelectionRange() == null) return;
                new DeleteRange(model, model.getSelectionRange()).execute_do();
            }
        };

        clearDocument = new AbstractAction("Clear document") {
            @Override public void actionPerformed(ActionEvent e) {
                List<String> lines = model.getLines();
                if (lines.isEmpty() || (lines.size() == 1 && lines.get(0).isEmpty())) return;
                int lastRow = lines.size() - 1;
                int lastCol = lines.get(lastRow).length();
                LocationRange whole = new LocationRange(new Location(0, 0), new Location(lastRow, lastCol));
                new DeleteRange(model, whole).execute_do();
            }
        };

        moveToStart = new AbstractAction("Cursor to document start") {
            @Override public void actionPerformed(ActionEvent e) {
                model.setCursorLocation(new Location(0, 0));
                model.setSelectionRange(null);
                model.notifyCursorObservers();
            }
        };

        moveToEnd = new AbstractAction("Cursor to document end") {
            @Override public void actionPerformed(ActionEvent e) {
                List<String> lines = model.getLines();
                int lastRow = lines.size() - 1;
                int lastCol = lines.get(lastRow).length();
                model.setCursorLocation(new Location(lastRow, lastCol));
                model.setSelectionRange(null);
                model.notifyCursorObservers();
            }
        };


        // undo and redo buttons now follow the undoObserver and listen for stack not being empty
        UndoManagerObserver undoObserver = (undoEmpty, redoEmpty) -> {
            undo.setEnabled(!undoEmpty);
            redo.setEnabled(!redoEmpty);
        };
        undoMgr.addObserver(undoObserver);

        // enable the button when we copied something and have something to paste
        ClipboardObserver clipboardObserver = () -> {
            boolean has = !clip.isEmpty();
            paste.setEnabled(has);
            pasteAndTake.setEnabled(has);
        };
        clip.addClipboardObserver(clipboardObserver);

        // cut copy etc. watch if the selectionRange is null
        Runnable selRefresh = () -> {
            boolean has = model.getSelectionRange() != null;
            cut.setEnabled(has);
            copy.setEnabled(has);
            deleteSelection.setEnabled(has);
        };


        CursorObserver cursorObs = loc -> selRefresh.run();
        TextObserver textObs = selRefresh::run;
        model.addCursorObserver(cursorObs);
        model.addTextObserver(textObs);

        // initial states of action buttons
        undo.setEnabled(!undoMgr.isUndoEmpty());
        redo.setEnabled(!undoMgr.isRedoEmpty());
        paste.setEnabled(!clip.isEmpty());
        pasteAndTake.setEnabled(!clip.isEmpty());
        selRefresh.run();
    }
}
