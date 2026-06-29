package software.ulpgc.kata7.ui.swing;

import software.ulpgc.kata7.model.Currency;
import software.ulpgc.kata7.ui.CurrencyDialog;

import javax.swing.*;
import java.util.List;

public class SwingCurrencyDialog extends JPanel implements CurrencyDialog {
    private final JComboBox<Currency> currencyList;

    public SwingCurrencyDialog(List<Currency> currencies) {
        currencyList = new JComboBox<Currency>(currencies.toArray(new Currency[0]));
        add(currencyList);
    }

    @Override
    public Currency get() {
        return (Currency) currencyList.getSelectedItem();
    }
}
