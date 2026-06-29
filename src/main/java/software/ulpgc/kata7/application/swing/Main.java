package software.ulpgc.kata7.application.swing;

import software.ulpgc.kata7.application.WebService;
import software.ulpgc.kata7.control.ExchangeMoneyCommand;
import software.ulpgc.kata7.io.ExchangeRateLoader;
import software.ulpgc.kata7.model.Currency;
import software.ulpgc.kata7.ui.swing.SwingMainFrame;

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
