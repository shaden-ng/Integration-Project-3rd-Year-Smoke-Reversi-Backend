package be.kdg.reversibackend.integration;

import be.kdg.reversibackend.application.GameService;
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

import static org.mockito.Mockito.*;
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
        UUID catalogGameId = UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"); // Use the actual game ID from properties

        StartGameRequestEvent event = new StartGameRequestEvent(
                lobbyId,
                catalogGameId,
                List.of(playerName1, playerName2),
                List.of(player1Id, player2Id)
        );

        // Create mock players
        Player mockPlayer1 = mock(Player.class);
        PlayerId mockPlayerId1 = new PlayerId(player1Id);
        when(mockPlayer1.getPlayerId()).thenReturn(mockPlayerId1);

        Player mockPlayer2 = mock(Player.class);
        PlayerId mockPlayerId2 = new PlayerId(player2Id);
        when(mockPlayer2.getPlayerId()).thenReturn(mockPlayerId2);

        // Mock createPlayerFromPlatform (not createPlayer!)
        when(playerService.createPlayerFromPlatform(
                eq(new PlayerId(player1Id)),
                eq(playerName1),
                eq(Disc.BLACK),
                eq(false)
        )).thenReturn(mockPlayer1);

        when(playerService.createPlayerFromPlatform(
                eq(new PlayerId(player2Id)),
                eq(playerName2),
                eq(Disc.WHITE),
                eq(false)
        )).thenReturn(mockPlayer2);

        // Create mock game
        Game mockGame = mock(Game.class);
        GameId mockGameId = new GameId(UUID.randomUUID());
        when(mockGame.getGameId()).thenReturn(mockGameId);

        when(gameService.addGameFromPlatform(lobbyId, player1Id, player2Id))
                .thenReturn(mockGame);

        // Act
        rabbitTemplate.convertAndSend(
                RabbitMQTopology.EXCHANGE_NAME,
                RabbitMQTopology.START_GAME_REQUEST_ROUTING_KEY,
                event
        );

        // Wait for async processing
        Thread.sleep(1000);

        // Assert
        verify(playerService, times(1))
                .createPlayerFromPlatform(
                        eq(new PlayerId(player1Id)),
                        eq(playerName1),
                        eq(Disc.BLACK),
                        eq(false)
                );

        verify(playerService, times(1))
                .createPlayerFromPlatform(
                        eq(new PlayerId(player2Id)),
                        eq(playerName2),
                        eq(Disc.WHITE),
                        eq(false)
                );

        verify(gameService, times(1))
                .addGameFromPlatform(lobbyId, player1Id, player2Id);

        verify(gameEventPublisher, times(1))
                .publishGameStarted(mockGame);
    }
}