package edu.itba.exchange.infrastructure.persistence.data;

import edu.itba.exchange.domain.entity.money.Currency;
import edu.itba.exchange.domain.entity.money.MoneyAmount;
import edu.itba.exchange.domain.persistence.SingleConversionEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class SingleConversionDataMapper {
	public SingleConversionDocument toDocument(SingleConversionEntity entity) {
		return new SingleConversionDocument(null, entity.date().toString(), entity.from().currency().toString(),
				entity.to().currency().toString(), entity.from().amount().doubleValue(),
				entity.to().amount().doubleValue());
	}

	public SingleConversionEntity toDomain(SingleConversionDocument doc) {
		return new SingleConversionEntity(
				LocalDate.parse(doc.getDate()),
				MoneyAmount.create(Currency.valueOf(doc.getBaseCurrency()), doc.getOriginalAmount()),
				MoneyAmount.create(Currency.valueOf(doc.getTargetCurrency()), doc.getConvertedAmount()));
	}
}
