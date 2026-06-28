import keys.*;
import models.TextEditorModel;
import view.*;
import view.MenuBar;

import javax.swing.*;
import java.awt.*;

public class InitializeEditor {

    //wires the keys as publishers and textEditor as listener!
    private static void initializeKeys(TextEditor textEditor){
        new UpKey(textEditor);
        new DownKey(textEditor);
        new LeftKey(textEditor);
        new RightKey(textEditor);
        new QuitKey(textEditor);
        new DeleteBeforeKey(textEditor);
        new DeleteAfterKey(textEditor);
        new DeleteSelectionKey(textEditor);
        new AlphaNumKey(textEditor);
        new CTRL_C(textEditor);
        new CTRL_V(textEditor);
        new CTRL_Z(textEditor);
        new CTRL_X(textEditor);
        new CTRL_SHIFT_V(textEditor);
        new CTRL_A(textEditor);
        new CTRL_Y(textEditor);
    }

    public static void initialize(TextEditor textEditor, TextEditorModel model, JFrame frame){
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1600, 1200);
        frame.setLayout(new BorderLayout());


        // Wire the states of action buttons to the text editor
        EditorActions actionButtons = new EditorActions(textEditor);

        frame.add(new ToolBar(actionButtons), BorderLayout.NORTH);
        frame.add(textEditor, BorderLayout.CENTER);
        frame.add(new StatusBar(model), BorderLayout.SOUTH);
        frame.setJMenuBar(new MenuBar(frame, textEditor, actionButtons));

        initializeKeys(textEditor);

        frame.setVisible(true);
    }
}
