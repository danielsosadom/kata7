package software.ulpgc.kata7.io;

import software.ulpgc.kata7.model.Currency;
import software.ulpgc.kata7.model.ExchangeRate;

public interface ExchangeRateLoader {
    ExchangeRate load(Currency from, Currency to);
}
