import geometry.Point;
import graphics.GraphicalObject;
import graphics.shapes.LineSegment;
import graphics.shapes.Oval;
import keys.DecreaseZKey;
import keys.EscapeKey;
import keys.GroupKey;
import keys.IncreaseZKey;
import keys.MoveDownKey;
import keys.MoveLeftKey;
import keys.MoveRightKey;
import keys.MoveUpKey;
import keys.StateKey;
import keys.UngroupKey;
import model.DocumentModel;
import keys.StateMouse;
import ui.Canvas;
import ui.GUI;
import ui.StatusBar;
import ui.ToolBar;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import java.util.List;

public class InitializePainter {

    // svaki listener se u konstruktoru sam registrira na canvas.
    private static void initializeKeys(Canvas canvas, GUI gui, DocumentModel model) {
        new EscapeKey(canvas, gui);
        new StateKey(canvas, gui);
        
        new MoveUpKey(canvas, model);
        new MoveDownKey(canvas, model);
        new MoveLeftKey(canvas, model);
        new MoveRightKey(canvas, model);
        new IncreaseZKey(canvas, model);
        new DecreaseZKey(canvas, model);
        new GroupKey(canvas, model);
        new UngroupKey(canvas, model);
    }

    private static void initializeMouse(Canvas canvas, GUI gui) {
        new StateMouse(canvas, gui);
    }

    public static void initialize(GUI gui, DocumentModel model, Canvas canvas, List<GraphicalObject> prototypes) {
        gui.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gui.setSize(1600, 1200);
        gui.setLayout(new BorderLayout());

        gui.add(new ToolBar(gui, model, prototypes), BorderLayout.NORTH);
        gui.add(canvas, BorderLayout.CENTER);

        StatusBar statusBar = new StatusBar();
        gui.setStatusBar(statusBar);
        gui.add(statusBar, BorderLayout.SOUTH);

        initializeKeys(canvas, gui, model);
        initializeMouse(canvas, gui);


        gui.setVisible(true);
        canvas.requestFocusInWindow();
    }

}
