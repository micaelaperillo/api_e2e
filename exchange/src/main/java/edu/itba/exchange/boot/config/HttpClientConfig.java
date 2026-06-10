package edu.itba.exchange.boot.config;

import edu.itba.exchange.http.base.HttpClient;
import edu.itba.exchange.infrastructure.exchangerate.http.RestTemplateHttpClient;
import edu.itba.exchange.infrastructure.exchangerate.http.UniRestHttpClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration
public class HttpClientConfig {

	@Lazy
	@Autowired
	private RestTemplateBuilder restTemplateBuilder;

	@Bean
	@RefreshScope
	public HttpClient httpClient(@Value("${http.client:unirest}") String client) {
		if ("unirest".equalsIgnoreCase(client)) {
			return new UniRestHttpClient();
		} else if ("resttemplate".equalsIgnoreCase(client)) {
			return new RestTemplateHttpClient(this.restTemplateBuilder);
		}
		throw new IllegalArgumentException("Unsupported HTTP client: " + client);
	}
}
