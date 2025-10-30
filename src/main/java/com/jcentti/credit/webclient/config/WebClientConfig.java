package com.jcentti.credit.webclient.config;

import com.jcentti.credit.webclient.client.AccountClient;
import com.jcentti.credit.webclient.client.CustomerClient;
import com.jcentti.credit.webclient.client.TransactionClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.circuitbreaker.ReactiveCircuitBreakerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    @Bean
    public TransactionClient transactionClient(WebClient.Builder webClientBuilder,
            ReactiveCircuitBreakerFactory circuitBreakerFactory,
            @Value("${web.baseurl.transactionservice}") String baseUrl) {
        return new TransactionClient(webClientBuilder, circuitBreakerFactory, baseUrl);
    }

    @Bean
    public CustomerClient customerClient(WebClient.Builder webClientBuilder,
            ReactiveCircuitBreakerFactory circuitBreakerFactory,
            @Value("${web.baseurl.customerservice}") String baseUrl) {
        return new CustomerClient(webClientBuilder, circuitBreakerFactory, baseUrl);
    }

    @Bean
    public AccountClient accountClient(WebClient.Builder webClientBuilder,
            ReactiveCircuitBreakerFactory circuitBreakerFactory,
            @Value("${web.baseurl.accountservice}") String baseUrl) {
        return new AccountClient(webClientBuilder, circuitBreakerFactory, baseUrl);
    }

    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder()
                .defaultHeader("Content-Type", "application/json");
    }
}
