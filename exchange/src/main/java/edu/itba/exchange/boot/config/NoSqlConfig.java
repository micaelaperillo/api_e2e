package edu.itba.exchange.boot.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@Profile("nosql")
@EnableMongoRepositories(basePackages = "edu.itba.exchange.infrastructure.persistence.data")
public class NoSqlConfig {
}
