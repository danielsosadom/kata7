package software.ulpgc.kata7.ui.swing;

import software.ulpgc.kata7.model.Money;
import software.ulpgc.kata7.ui.MoneyDisplay;

import javax.swing.*;

public class SwingMoneyDisplay extends JPanel implements MoneyDisplay {
    private final JLabel label;

    public SwingMoneyDisplay() {
        label = new JLabel("0.0");
        add(label);
    }

    @Override
    public void show(Money money) {
        label.setText(money.toString());
    }
}
