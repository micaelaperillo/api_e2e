package edu.itba.exchange.api.controller.mapper;

import edu.itba.exchange.converter.api.domain.ConvertedAmount;
import edu.itba.exchange.converter.api.domain.SingleConversionRequest;
import edu.itba.exchange.domain.entity.money.Currency;
import edu.itba.exchange.domain.entity.money.MoneyAmount;

import java.math.BigDecimal;

public class SingleConversionMapper {
	public MoneyAmount toMoneyAmount(final SingleConversionRequest request) {
		return MoneyAmount.create(Currency.valueOf(request.getFrom().name()), BigDecimal.valueOf(request.getAmount()));
	}

	public Currency toCurrency(final SingleConversionRequest request) {
		return Currency.valueOf(request.getTo().name());
	}

	public ConvertedAmount toConvertedAmount(final MoneyAmount result) {
		return new ConvertedAmount()
				.currency(edu.itba.exchange.converter.api.domain.Currency.valueOf(result.currency().name()))
				.amount(result.amount().doubleValue());
	}
}
