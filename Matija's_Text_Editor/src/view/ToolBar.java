package view;

import javax.swing.*;

public class ToolBar extends JToolBar {

    public ToolBar(EditorActions actions) {
        setFloatable(false);

        add(new JButton(actions.undo));
        add(new JButton(actions.redo));
        addSeparator();
        add(new JButton(actions.cut));
        add(new JButton(actions.copy));
        add(new JButton(actions.paste));
    }
}
