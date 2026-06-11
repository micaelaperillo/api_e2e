package edu.itba.exchange;

import edu.itba.exchange.application.HttpExchangeRateProvider;
import edu.itba.exchange.application.usecase.CurrencyConverterImpl;
import edu.itba.exchange.domain.entity.money.Currency;
import edu.itba.exchange.domain.entity.money.MoneyAmount;
import edu.itba.exchange.domain.persistence.ExchangePersistence;
import edu.itba.exchange.domain.usecases.exchangerate.CurrencyConverter;
import edu.itba.exchange.infrastructure.exchangerate.http.UniRestHttpClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = {CurrencyConverterImpl.class, HttpExchangeRateProvider.class, UniRestHttpClient.class})
class CurrencyConverterIT extends IntegrationTest {

	@MockitoBean
	private ExchangePersistence exchangePersistence;

	@Autowired
	private CurrencyConverter currencyConverter;

	@Test
	void givenTheRequestFailsThenTheConversionShouldBeZero() {

		final var moneyAmount = MoneyAmount.create(Currency.EUR, 100);
		final var result = this.currencyConverter.convert(moneyAmount, Currency.USD);
		assertThat(result, is(MoneyAmount.create(Currency.USD, 10200)));
	}
}
