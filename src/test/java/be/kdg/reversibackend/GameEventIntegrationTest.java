package be.kdg.reversibackend;

import be.kdg.reversibackend.application.GameService;
import be.kdg.reversibackend.domain.game.*;
import be.kdg.reversibackend.infrastructure.RabbitMQ.*;
import be.kdg.reversibackend.infrastructure.RabbitMQ.config.RabbitMQTopology;
import be.kdg.reversibackend.infrastructure.RabbitMQ.events.StartGameRequestEvent;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.mockito.Mockito.*;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.*;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.*;

import java.util.List;
import java.util.UUID;

@SpringBootTest
@ActiveProfiles("test")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class GameEventIntegrationTest {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @MockitoBean
    private GameService gameService;

    @MockitoBean
    private GameEventPublisher gameEventPublisher;

    @Test
    void testStartGameRequestListener() throws InterruptedException {
        // Arrange
        UUID player1 = UUID.randomUUID();
        UUID player2 = UUID.randomUUID();
        UUID lobbyId = UUID.randomUUID();
        String playerName1 = player1.toString();
        UUID catalogGameId = UUID.randomUUID();

        StartGameRequestEvent event = new StartGameRequestEvent(
                lobbyId,
                catalogGameId,playerName1,
                List.of(player1, player2)
        );

        Game mockGame = mock(Game.class);
        GameId mockId = mock(GameId.class);
        when(mockId.id()).thenReturn(UUID.randomUUID());
        when(mockGame.getGameId()).thenReturn(mockId);
        when(gameService.addGame(player1, player2)).thenReturn(mockGame);
        // Act
        rabbitTemplate.convertAndSend(
                RabbitMQTopology.EXCHANGE_NAME,
                RabbitMQTopology.START_GAME_REQUEST_ROUTING_KEY,
                event
        );

        // Wait for async
        Thread.sleep(1000);

        // Assert
        verify(gameService, times(1))
                .addGame(player1, player2);

        verify(gameEventPublisher, times(1))
                .publishGameStarted(mockGame);
    }
}