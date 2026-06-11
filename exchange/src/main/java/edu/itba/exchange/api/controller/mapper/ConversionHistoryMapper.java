package edu.itba.exchange.api.controller.mapper;

import edu.itba.exchange.converter.api.domain.ConversionHistoryResponse;
import edu.itba.exchange.converter.api.domain.ConversionRecord;
import edu.itba.exchange.converter.api.domain.ConvertedAmount;
import edu.itba.exchange.converter.api.domain.Currency;
import edu.itba.exchange.domain.persistence.SingleConversionEntity;

import java.util.List;

public class ConversionHistoryMapper {

	public ConversionRecord toConversionRecord(final SingleConversionEntity entity) {
		final var from = new ConvertedAmount()
				.currency(Currency.valueOf(entity.from().currency().name()))
				.amount(entity.from().amount().doubleValue());
		final var to = new ConvertedAmount()
				.currency(Currency.valueOf(entity.to().currency().name()))
				.amount(entity.to().amount().doubleValue());
		return new ConversionRecord()
				.date(entity.date())
				.from(from)
				.to(to);
	}

	public ConversionHistoryResponse toConversionHistoryResponse(final List<SingleConversionEntity> entities) {
		final var records = entities.stream().map(this::toConversionRecord).toList();
		return new ConversionHistoryResponse().conversions(records);
	}
}
