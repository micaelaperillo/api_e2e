package edu.itba.exchange.application.usecase;

import edu.itba.exchange.domain.persistence.ExchangePersistence;
import edu.itba.exchange.domain.persistence.SingleConversionEntity;
import edu.itba.exchange.domain.usecases.exchangerate.GetAllConversions;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllConversionsImpl implements GetAllConversions {

	private final ExchangePersistence exchangePersistence;

	@Override
	public List<SingleConversionEntity> getAll() {
		return this.exchangePersistence.findAll();
	}
}
