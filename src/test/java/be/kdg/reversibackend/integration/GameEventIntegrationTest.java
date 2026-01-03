package be.kdg.reversibackend.integration;

import be.kdg.reversibackend.application.GameService;
// FIX: Import PlayerService and other necessary domain objects for mocking
import be.kdg.reversibackend.application.PlayerService;
import be.kdg.reversibackend.domain.Disc;
import be.kdg.reversibackend.domain.player.Player;
import be.kdg.reversibackend.domain.player.PlayerId;

import be.kdg.reversibackend.domain.game.*;
import be.kdg.reversibackend.infrastructure.RabbitMQ.*;
import be.kdg.reversibackend.infrastructure.RabbitMQ.config.RabbitMQTopology;
import be.kdg.reversibackend.infrastructure.RabbitMQ.events.StartGameRequestEvent;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

// FIX: Import for ArgumentMatchers
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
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
    private PlayerService playerService;

    @MockitoBean
    private GameEventPublisher gameEventPublisher;

    @Test
    void testStartGameRequestListener() throws InterruptedException {
        // Arrange
        UUID player1Id = UUID.randomUUID();
        UUID player2Id = UUID.randomUUID();
        UUID lobbyId = UUID.randomUUID();
        String playerName1 = "Alice";
        String playerName2 = "Bob";
        UUID catalogGameId = UUID.randomUUID();

        StartGameRequestEvent event = new StartGameRequestEvent(
                lobbyId,
                catalogGameId,
                List.of(playerName1, playerName2),
                List.of(player1Id, player2Id)
        );

        PlayerId mockPlayerId1 = mock(PlayerId.class);
        when(mockPlayerId1.id()).thenReturn(player1Id);
        Player mockPlayer1 = mock(Player.class);
        when(mockPlayer1.getPlayerId()).thenReturn(mockPlayerId1);

        PlayerId mockPlayerId2 = mock(PlayerId.class);
        when(mockPlayerId2.id()).thenReturn(player2Id);
        Player mockPlayer2 = mock(Player.class);
        when(mockPlayer2.getPlayerId()).thenReturn(mockPlayerId2);

        when(playerService.createPlayerFromPlatform(
                any(PlayerId.class), eq("Alice"), eq(Disc.BLACK), eq(false)
        )).thenReturn(mockPlayer1);

        when(playerService.createPlayerFromPlatform(
                any(PlayerId.class), eq("Bob"), eq(Disc.WHITE), eq(false)
        )).thenReturn(mockPlayer2);when(playerService.createPlayerFromPlatform(
                any(PlayerId.class), eq("Alice"), eq(Disc.BLACK), eq(false)
        )).thenReturn(mockPlayer1);

        when(playerService.createPlayerFromPlatform(
                any(PlayerId.class), eq("Bob"), eq(Disc.WHITE), eq(false)
        )).thenReturn(mockPlayer2);when(playerService.createPlayerFromPlatform(
                any(PlayerId.class), eq("Alice"), eq(Disc.BLACK), eq(false)
        )).thenReturn(mockPlayer1);

        when(playerService.createPlayerFromPlatform(
                any(PlayerId.class), eq("Bob"), eq(Disc.WHITE), eq(false)
        )).thenReturn(mockPlayer2);


        Game mockGame = mock(Game.class);
        GameId mockId = mock(GameId.class);
        when(mockId.id()).thenReturn(UUID.randomUUID());
        when(mockGame.getGameId()).thenReturn(mockId);

        when(gameService.addGameFromPlatform(lobbyId, player1Id, player2Id)).thenReturn(mockGame);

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
                .addGameFromPlatform(lobbyId, player1Id, player2Id);

        verify(gameEventPublisher, times(1))
                .publishGameStarted(mockGame);
    }
}