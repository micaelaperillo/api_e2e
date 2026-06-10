package edu.itba.exchange.domain.model;

import edu.itba.exchange.domain.entity.money.Currency;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record HistoricalExchangeRateRequest(LocalDate date, Currency baseCurrency, List<Currency> targetCurrencies) {
}
