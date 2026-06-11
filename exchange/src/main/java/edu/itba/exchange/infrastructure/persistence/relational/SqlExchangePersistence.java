package edu.itba.exchange.infrastructure.persistence.relational;

import edu.itba.exchange.domain.persistence.ExchangePersistence;
import edu.itba.exchange.domain.persistence.SingleConversionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
@Profile("sql")
public class SqlExchangePersistence implements ExchangePersistence {

	private final SingleConversionSqlMapper singleConversionSqlMapper;
	private final SingleConversionJpaRepository singleConversionJpaRepository;

	@Override
	public void save(SingleConversionEntity entity) {
		final var sqlEntity = this.singleConversionSqlMapper.toSql(entity);
		this.singleConversionJpaRepository.save(sqlEntity);
	}

	@Override
	public List<SingleConversionEntity> findAll() {
		return this.singleConversionJpaRepository.findAll()
				.stream()
				.map(this.singleConversionSqlMapper::toDomain)
				.toList();
	}

	public Optional<SingleConversionEntity> findById(long id) {
		return this.singleConversionJpaRepository.findById(id).map(this.singleConversionSqlMapper::toDomain);
	}
}
