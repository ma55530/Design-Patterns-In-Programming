package ui;

import state.State;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.FlowLayout;

public class StatusBar extends JPanel {

    private final JLabel value = new JLabel();

    public StatusBar() {
        setLayout(new FlowLayout(FlowLayout.LEFT, 8, 4));
        setBorder(BorderFactory.createEtchedBorder());
        add(new JLabel("Stanje:"));
        add(value);
    }

    public void update(State state) {
        value.setText(state.getStateName());
    }
}
