package edu.itba.exchange.domain.model;

import edu.itba.exchange.domain.entity.money.Currency;
import lombok.Builder;

import java.util.List;

@Builder
public record LatestExchangeRateRequest(Currency baseCurrency, List<Currency> targetCurrencies) {
}
