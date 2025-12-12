package be.kdg.reversibackend;

import org.springframework.boot.testcontainers.service.connection.*;
import org.springframework.context.annotation.*;
import org.testcontainers.containers.*;
import org.testcontainers.utility.*;

@Configuration
public class TestContainerConfig {

    @Bean
    @ServiceConnection
    RabbitMQContainer rabbitMQContainer() {
        return new RabbitMQContainer(DockerImageName.parse("rabbitmq:3.13-management"))
                .withAdminPassword("admin");
    }

    @Bean
    @ServiceConnection
    PostgreSQLContainer<?> postgreSQLContainer() {
        return new PostgreSQLContainer<>(DockerImageName.parse("postgres:18.1"))
                .withDatabaseName("testdb")
                .withUsername("test")
                .withPassword("test");
    }
}