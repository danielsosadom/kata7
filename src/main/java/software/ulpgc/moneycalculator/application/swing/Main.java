package software.ulpgc.moneycalculator.application.swing;

import software.ulpgc.moneycalculator.application.WebService;
import software.ulpgc.moneycalculator.control.ExchangeMoneyCommand;
import software.ulpgc.moneycalculator.io.ExchangeRateLoader;
import software.ulpgc.moneycalculator.model.Currency;
import software.ulpgc.moneycalculator.ui.swing.SwingMainFrame;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Currency> currencies = new WebService.CurrencyLoader().loadAll();
        ExchangeRateLoader loader = new WebService.ExchangeRateLoader();
        SwingMainFrame frame = new SwingMainFrame(currencies);
        frame.put("calculate", new ExchangeMoneyCommand(
                frame.getMoneyDialog(),
                frame.getCurrencyDialog(),
                loader,
                frame.getMoneyDisplay()
        ));
        frame.setVisible(true);
    }
}
