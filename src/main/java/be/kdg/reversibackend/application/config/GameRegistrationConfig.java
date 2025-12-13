package be.kdg.reversibackend.application.config;

import be.kdg.reversibackend.infrastructure.RabbitMQ.GameEventPublisher;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GameRegistrationConfig {

    @Bean
    ApplicationRunner registerGame(GameEventPublisher eventPublisher) {
        return args -> eventPublisher.publishGameRegistration();
    }
}