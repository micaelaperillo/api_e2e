package edu.itba.exchange.api.controller;

import edu.itba.exchange.ExchangeApi;
import edu.itba.exchange.api.controller.mapper.ConversionHistoryMapper;
import edu.itba.exchange.api.controller.mapper.SingleConversionMapper;
import edu.itba.exchange.converter.api.domain.ConversionHistoryResponse;
import edu.itba.exchange.converter.api.domain.ConvertedAmount;
import edu.itba.exchange.converter.api.domain.SingleConversionRequest;
import edu.itba.exchange.domain.usecases.exchangerate.CurrencyConverter;
import edu.itba.exchange.domain.usecases.exchangerate.GetAllConversions;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ExchangeController implements ExchangeApi {

	private final CurrencyConverter currencyConverter;
	private final GetAllConversions getAllConversions;
	private final SingleConversionMapper singleConversionMapper = new SingleConversionMapper();
	private final ConversionHistoryMapper conversionHistoryMapper = new ConversionHistoryMapper();

	@Override
	@RequestMapping("v1/exchange/convert")
	public ResponseEntity<ConvertedAmount> convertToSingleCurrency(final SingleConversionRequest request) {
		final var moneyAmount = this.singleConversionMapper.toMoneyAmount(request);
		final var requestedCurrency = this.singleConversionMapper.toCurrency(request);
		final var result = this.currencyConverter.convert(moneyAmount, requestedCurrency);
		final var convertedAmount = this.singleConversionMapper.toConvertedAmount(result);
		return ResponseEntity.ok(convertedAmount);
	}

	@Override
	@RequestMapping("v1/exchange/conversions")
	public ResponseEntity<ConversionHistoryResponse> getAllConversions() {
		final var entities = this.getAllConversions.getAll();
		return ResponseEntity.ok(this.conversionHistoryMapper.toConversionHistoryResponse(entities));
	}

}
