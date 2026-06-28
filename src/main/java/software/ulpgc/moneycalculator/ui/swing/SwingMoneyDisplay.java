package software.ulpgc.moneycalculator.ui.swing;

import software.ulpgc.moneycalculator.model.Money;
import software.ulpgc.moneycalculator.ui.MoneyDisplay;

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
