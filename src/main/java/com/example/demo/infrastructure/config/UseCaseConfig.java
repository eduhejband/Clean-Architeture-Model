package com.example.demo.infrastructure.config;


import com.example.demo.core.usecase.GetAccountByIdUseCase;
import com.example.demo.core.usecase.port.AccountRepositoryPort;
import com.example.demo.core.usecase.port.CacheClientPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public GetAccountByIdUseCase getAccountByIdUseCase(AccountRepositoryPort accountRepositoryPort,
                                                       CacheClientPort cacheClientPort) {
        return new GetAccountByIdUseCase(accountRepositoryPort, cacheClientPort);
    }
}
