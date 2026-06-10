package edu.itba.exchange.http.base;

public interface HttpClient {
	<T> HttpResponse<T> get(HttpRequest<T> request);
}
