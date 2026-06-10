package edu.itba.exchange.domain.usecases.exchangerate;

import edu.itba.exchange.domain.entity.money.Currency;
import edu.itba.exchange.domain.entity.money.MoneyAmount;
import edu.itba.exchange.domain.model.HistoricalRate;

import java.time.LocalDate;
import java.util.List;

public interface GetHistoricalRates {
	HistoricalRate getHistoricalRate(MoneyAmount moneyAmount, List<Currency> targetCurrencies, LocalDate date);
}
