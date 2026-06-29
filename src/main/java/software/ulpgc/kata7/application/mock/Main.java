package software.ulpgc.kata7.application.mock;

import software.ulpgc.kata7.application.WebService;
import software.ulpgc.kata7.model.Currency;
import software.ulpgc.kata7.model.ExchangeRate;

import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        List<Currency> currencies = new WebService.CurrencyLoader().loadAll();
        ExchangeRate exchangeRate = new WebService.ExchangeRateLoader().load(currencies.get(0), currencies.get(1));
        System.out.println(exchangeRate);
    }
}
