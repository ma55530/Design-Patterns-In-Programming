package observers;

public interface UndoManagerObserver {
    void updateUndoState(boolean undoEmpty, boolean redoEmpty);
}
