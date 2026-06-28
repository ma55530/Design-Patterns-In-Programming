package view;

import models.*;
import observers.*;

import javax.swing.*;
import java.awt.*;
import java.util.Iterator;
import java.util.List;

public class TextEditor extends JPanel implements CursorObserver, TextObserver {

    private static final int PADDING_Y = 5;
    private static final int PADDING_X = 5;

    private final TextEditorModel model;

    public TextEditor(TextEditorModel model) {
        this.model = model;

        model.addCursorObserver(this);
        model.addTextObserver(this);

        setFocusable(true);
    }

    public TextEditorModel getModel() {
        return model;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        FontMetrics fm = g.getFontMetrics();
        int lineHeight = fm.getHeight();
        int ascent = fm.getAscent();

        List<String> lines = model.getLines();

        // selection
        LocationRange selectionRange = model.getSelectionRange();

        if (selectionRange != null && !lines.isEmpty()) {

            Location start = selectionRange.getStart();
            Location end = selectionRange.getEnd();

            if (start.compareTo(end) > 0) {
                Location tmp = start;
                start = end;
                end = tmp;
            }

            int startRow = Math.max(0, Math.min(start.getRow(), lines.size() - 1));
            int endRow   = Math.max(0, Math.min(end.getRow(), lines.size() - 1));

            for (int row = startRow; row <= endRow; row++) {

                String line = lines.get(row);
                int y = PADDING_Y + row * lineHeight;

                int x1, x2;

                if (row == startRow) {
                    int sc = Math.min(start.getColumn(), line.length());
                    x1 = PADDING_X + fm.stringWidth(line.substring(0, sc));
                } else {
                    x1 = PADDING_X;
                }

                if (row == endRow) {
                    int ec = Math.min(end.getColumn(), line.length());
                    x2 = PADDING_X + fm.stringWidth(line.substring(0, ec));
                } else {
                    x2 = PADDING_X + fm.stringWidth(line);
                }

                g.setColor(new Color(75, 248, 144, 160));
                g.fillRect(x1, y, x2 - x1, lineHeight);
            }
        }

        // text, prints/draws the text
        g.setColor(Color.BLACK);
        int baseline = PADDING_Y + ascent;

        Iterator<String> it = model.allLines();
        while (it.hasNext()) {
            g.drawString(it.next(), PADDING_X, baseline);
            baseline += lineHeight;
        }

        // cursor, set's the cursors location and draws it
        Location cursor = model.getCursorLocation();
        int row = Math.min(cursor.getRow(), lines.size() - 1);
        String currentLine = lines.get(row);

        int col = Math.min(cursor.getColumn(), currentLine.length());

        int cursorX = PADDING_X + fm.stringWidth(currentLine.substring(0, col));
        int cursorY = PADDING_Y + row * lineHeight;

        g.drawLine(cursorX, cursorY, cursorX, cursorY + lineHeight);
    }

    @Override
    public void updateCursorLocation(Location loc) {
        repaint();
    }

    @Override
    public void updateText() {
        repaint();
    }
}