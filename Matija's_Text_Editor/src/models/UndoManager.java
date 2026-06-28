package models;

import commands.EditAction;
import observers.UndoManagerObserver;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class UndoManager {
    private static UndoManager instance;

    private Stack<EditAction> undoStack;
    private Stack<EditAction> redoStack;
    private boolean isExecutingUndoRedo = false;
    private final List<UndoManagerObserver> observers = new ArrayList<>();

    private UndoManager(){
        undoStack = new Stack<EditAction>();
        redoStack = new Stack<EditAction>();
    }

    public static UndoManager getInstance(){
        if (instance == null) {
            instance = new UndoManager();
        }
        return instance;
    }

    public void addObserver(UndoManagerObserver o)    { observers.add(o); }
    public void removeObserver(UndoManagerObserver o) { observers.remove(o); }

    private void notifyStateChanged(){
        for (UndoManagerObserver o : observers) {
            o.updateUndoState(undoStack.isEmpty(), redoStack.isEmpty());
        }
    }

    public boolean isUndoEmpty() { return undoStack.isEmpty(); }
    public boolean isRedoEmpty() { return redoStack.isEmpty(); }

    public void lock()   { isExecutingUndoRedo = true; }
    public void unlock() { isExecutingUndoRedo = false; }

    public void undo(){
        if(!undoStack.isEmpty() && !isExecutingUndoRedo){
            EditAction command = undoStack.pop();
            redoStack.push(command);
            command.execute_undo();
            notifyStateChanged();
        }
    }

    public void redo(){
        if(redoStack.isEmpty() || isExecutingUndoRedo) return;
        EditAction command = redoStack.pop();
        undoStack.push(command);
        lock();
        try {
            command.execute_do();
        } finally {
            unlock();
        }
        notifyStateChanged();
    }

    public void push(EditAction c){
        if(isExecutingUndoRedo) return;
        redoStack = new Stack<EditAction>();
        undoStack.push(c);
        notifyStateChanged();
    }
}
