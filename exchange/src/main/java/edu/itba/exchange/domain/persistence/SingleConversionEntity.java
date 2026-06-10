package edu.itba.exchange.domain.persistence;

import edu.itba.exchange.domain.entity.money.MoneyAmount;

import java.time.LocalDate;

public record SingleConversionEntity(LocalDate date, MoneyAmount from, MoneyAmount to) {

}
