package edu.itba.exchange.domain.usecases.exchangerate;

import edu.itba.exchange.domain.persistence.SingleConversionEntity;

import java.util.List;

public interface GetAllConversions {
	List<SingleConversionEntity> getAll();
}
