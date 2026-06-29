package software.ulpgc.kata7.io;

import software.ulpgc.kata7.model.Currency;

import java.util.List;

public interface CurrencyLoader {
    List<Currency> loadAll();
}
