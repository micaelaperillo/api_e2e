package edu.itba.exchange.infrastructure.persistence.data;

import edu.itba.exchange.domain.persistence.ExchangePersistence;
import edu.itba.exchange.domain.persistence.SingleConversionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
@Profile("nosql")
public class SingleConversionDataRepository implements ExchangePersistence {

	private final SingleConversionDataMapper singleConversionDataMapper;
	private final SingleConversionMongoRepository singleConversionMongoRepository;

	@Override
	public void save(final SingleConversionEntity entity) {
		this.singleConversionMongoRepository.save(this.singleConversionDataMapper.toDocument(entity));
	}
}
