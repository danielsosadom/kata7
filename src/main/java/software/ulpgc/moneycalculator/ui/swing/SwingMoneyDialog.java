package software.ulpgc.moneycalculator.ui.swing;

import software.ulpgc.moneycalculator.model.Currency;
import software.ulpgc.moneycalculator.model.Money;
import software.ulpgc.moneycalculator.ui.MoneyDialog;

import javax.swing.*;
import java.text.NumberFormat;
import java.util.List;

public class SwingMoneyDialog extends JPanel implements MoneyDialog {
    private final SwingCurrencyDialog currencyDialog;
    private final JFormattedTextField amountField;

    public SwingMoneyDialog(List<Currency> currencies) {
        currencyDialog = new SwingCurrencyDialog(currencies);
        amountField = getFormattedField();
        add(amountField);
        add(currencyDialog);
    }

    private JFormattedTextField getFormattedField() {
        NumberFormat format = NumberFormat.getNumberInstance();
        format.setMinimumFractionDigits(2);
        format.setMaximumFractionDigits(2);
        JFormattedTextField field = new JFormattedTextField(format);
        field.setValue(0.0);
        field.setColumns(10);
        return field;
    }

    @Override
    public Money get() {
        return new Money(
                ((Number) amountField.getValue()).doubleValue(),
                currencyDialog.get()
        );
    }
}
