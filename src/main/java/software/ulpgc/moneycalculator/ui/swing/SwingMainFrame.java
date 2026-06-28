package software.ulpgc.moneycalculator.ui.swing;

import software.ulpgc.moneycalculator.control.Command;
import software.ulpgc.moneycalculator.model.Currency;
import software.ulpgc.moneycalculator.ui.CurrencyDialog;
import software.ulpgc.moneycalculator.ui.MoneyDialog;
import software.ulpgc.moneycalculator.ui.MoneyDisplay;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SwingMainFrame extends JFrame {
    private final SwingCurrencyDialog currencyDialog;
    private final SwingMoneyDialog moneyDialog;
    private final SwingMoneyDisplay moneyDisplay;
    private final Map<String, Command> commands;
    private final JButton calculateButton;

    public SwingMainFrame(List<Currency> currencies) {
        moneyDisplay = new SwingMoneyDisplay();
        currencyDialog = new SwingCurrencyDialog(currencies);
        moneyDialog = new SwingMoneyDialog(currencies);
        commands = new HashMap<>();
        calculateButton = getCalculateButton();
        setTitle("Money Calculator");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        add(moneyDialog);
        add(currencyDialog);
        add(calculateButton);
        add(moneyDisplay);
    }

    private JButton getCalculateButton() {
        JButton button = new JButton("Calculate");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                commands.get("calculate").execute();
            }
        });
        return button;
    }

    public CurrencyDialog getCurrencyDialog() {
        return currencyDialog;
    }

    public MoneyDialog getMoneyDialog() {
        return moneyDialog;
    }

    public MoneyDisplay getMoneyDisplay() {
        return moneyDisplay;
    }

    public void put(String name, Command command){
        commands.put(name, command);
    }
}
