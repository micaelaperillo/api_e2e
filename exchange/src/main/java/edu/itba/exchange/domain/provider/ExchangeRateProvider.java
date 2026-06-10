package edu.itba.exchange.domain.provider;

import edu.itba.exchange.domain.model.ExchangeRateResponse;
import edu.itba.exchange.domain.model.HistoricalExchangeRateRequest;
import edu.itba.exchange.domain.model.HistoricalExchangeRateResponse;
import edu.itba.exchange.domain.model.LatestExchangeRateRequest;

public interface ExchangeRateProvider {

	ExchangeRateResponse getExchangeRate(LatestExchangeRateRequest request);

	HistoricalExchangeRateResponse getHistoricalExchangeRate(HistoricalExchangeRateRequest request);
}
