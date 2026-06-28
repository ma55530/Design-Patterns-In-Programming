package view;

import models.Location;
import models.TextEditorModel;
import observers.CursorObserver;
import observers.TextObserver;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;

public class StatusBar extends JPanel implements CursorObserver, TextObserver {

    private final TextEditorModel model;
    private final JLabel cursorLabel = new JLabel();
    private final JLabel linesLabel  = new JLabel();

    public StatusBar(TextEditorModel model) {
        this.model = model;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));

        cursorLabel.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
        linesLabel.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));

        add(cursorLabel, BorderLayout.WEST);
        add(linesLabel,  BorderLayout.EAST);

        model.addCursorObserver(this);
        model.addTextObserver(this);

        refresh();
    }

    private void refresh() {
        Location c = model.getCursorLocation();
        cursorLabel.setText("Cursor: row " + (c.getRow() + 1) + ", col " + (c.getColumn() + 1));
        linesLabel.setText("Lines: " + model.getLines().size());
    }

    @Override
    public void updateCursorLocation(Location loc) {
        refresh();
    }

    @Override
    public void updateText() {
        refresh();
    }
}
