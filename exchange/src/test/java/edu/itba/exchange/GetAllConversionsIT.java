package edu.itba.exchange;

import edu.itba.exchange.converter.api.domain.ConversionHistoryResponse;
import edu.itba.exchange.converter.api.domain.Currency;
import edu.itba.exchange.converter.api.domain.SingleConversionRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = edu.itba.exchange.boot.Application.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("sql")
class GetAllConversionsIT extends IntegrationTest {

	@Autowired
	private TestRestTemplate restTemplate;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@BeforeEach
	void cleanDatabase() {
		jdbcTemplate.execute("DELETE FROM single_conversion");
	}

	@Test
	void givenAPersistedConversionThenGetAllConversionsReturnsIt() {
		final var headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		final var conversionRequest = new SingleConversionRequest().from(Currency.EUR).to(Currency.USD).amount(100.0);

		final var postResponse = restTemplate.postForEntity("/v1/exchange/convert", new HttpEntity<>(conversionRequest, headers), String.class);
		assertThat("POST /convert should succeed", postResponse.getStatusCode().value(), is(200));

		final var response = restTemplate.getForEntity("/v1/exchange/conversions", ConversionHistoryResponse.class);

		assertThat(response.getStatusCode().value(), is(200));
		assertThat(response.getBody().getConversions(), hasSize(1));
		final var record = response.getBody().getConversions().get(0);
		assertThat(record.getFrom().getCurrency(), is(Currency.EUR));
		assertThat(record.getTo().getCurrency(), is(Currency.USD));
		assertThat(record.getTo().getAmount(), is(10200.0));
	}
}
