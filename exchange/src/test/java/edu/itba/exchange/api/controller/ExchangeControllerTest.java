package edu.itba.exchange.api.controller;

import edu.itba.exchange.converter.api.domain.Currency;
import edu.itba.exchange.converter.api.domain.SingleConversionRequest;
import edu.itba.exchange.domain.entity.money.MoneyAmount;
import edu.itba.exchange.domain.persistence.SingleConversionEntity;
import edu.itba.exchange.domain.usecases.exchangerate.CurrencyConverter;
import edu.itba.exchange.domain.usecases.exchangerate.GetAllConversions;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ExchangeControllerTest {

	@Mock
	private CurrencyConverter currencyConverter;

	@Mock
	private GetAllConversions getAllConversions;

	@Test
	void testSingleRequest() {
		// Given
		final var requestedCurrency = edu.itba.exchange.domain.entity.money.Currency.EUR;
		final var expectedAmount = MoneyAmount.create(requestedCurrency, BigDecimal.valueOf(87.0));
		final var requestedAmount = MoneyAmount.create(edu.itba.exchange.domain.entity.money.Currency.USD,
				BigDecimal.valueOf(100));

		final var request = new SingleConversionRequest().to(Currency.EUR).from(Currency.USD).amount(100.0);
		final var controller = new ExchangeController(this.currencyConverter, this.getAllConversions);

		when(this.currencyConverter.convert(requestedAmount, requestedCurrency)).thenReturn(expectedAmount);

		// When
		final var result = controller.convertToSingleCurrency(request);

		// Then
		Assertions.assertEquals(expectedAmount.amount().doubleValue(), result.getBody().getAmount());
		Assertions.assertEquals(expectedAmount.currency().name(), result.getBody().getCurrency().name());
	}

	@Test
	void testGetAllConversions() {
		// Given
		final var from = MoneyAmount.create(edu.itba.exchange.domain.entity.money.Currency.EUR, BigDecimal.valueOf(100));
		final var to = MoneyAmount.create(edu.itba.exchange.domain.entity.money.Currency.USD, BigDecimal.valueOf(102));
		final var entity = new SingleConversionEntity(LocalDate.of(2026, 6, 10), from, to);

		final var controller = new ExchangeController(this.currencyConverter, this.getAllConversions);
		when(this.getAllConversions.getAll()).thenReturn(List.of(entity));

		// When
		final var result = controller.getAllConversions();

		// Then
		Assertions.assertNotNull(result.getBody());
		Assertions.assertEquals(1, result.getBody().getConversions().size());
		final var record = result.getBody().getConversions().get(0);
		Assertions.assertEquals(LocalDate.of(2026, 6, 10), record.getDate());
		Assertions.assertEquals(Currency.EUR, record.getFrom().getCurrency());
		Assertions.assertEquals(100.0, record.getFrom().getAmount());
		Assertions.assertEquals(Currency.USD, record.getTo().getCurrency());
		Assertions.assertEquals(102.0, record.getTo().getAmount());
	}
}
