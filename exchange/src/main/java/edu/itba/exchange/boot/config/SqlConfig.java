package edu.itba.exchange.boot.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Profile("sql")
@Configuration
@EntityScan(basePackages = "edu.itba.exchange.infrastructure.persistence.relational")
@EnableJpaRepositories(basePackages = "edu.itba.exchange.infrastructure.persistence.relational")
public class SqlConfig {
}
