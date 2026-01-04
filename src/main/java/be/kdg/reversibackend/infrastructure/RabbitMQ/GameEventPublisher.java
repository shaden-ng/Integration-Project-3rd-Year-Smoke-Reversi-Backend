package be.kdg.reversibackend.infrastructure.RabbitMQ;

import be.kdg.reversibackend.api.dto.game.GameAchievementDto;
import be.kdg.reversibackend.domain.*;
import be.kdg.reversibackend.domain.game.*;
import be.kdg.reversibackend.infrastructure.RabbitMQ.config.*;
import be.kdg.reversibackend.infrastructure.RabbitMQ.events.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.*;

@Component
public class GameEventPublisher {
    private static final Logger logger = LoggerFactory.getLogger(GameEventPublisher.class);

    private final RabbitTemplate rabbitTemplate;
    private final UUID reversiGameId;
    private final String reversiFrontendUrl;

    public GameEventPublisher(RabbitTemplate rabbitTemplate, @Value("${game.id}") UUID reversiGameId, @Value("${game.frontend.url}") String reversiFrontendUrl) {
        this.rabbitTemplate = rabbitTemplate;
        this.reversiGameId = reversiGameId;
        this.reversiFrontendUrl = reversiFrontendUrl;
    }

    public void publishGameStarted(Game game) {
        GameStartedEvent event = new GameStartedEvent(
                UUID.randomUUID(),
                LocalDateTime.now(),
                reversiGameId,
                game.getGameId().id(),
                game.getLobbyId(),
                List.of(game.getBlackPlayer().getPlayerId().id(), game.getWhitePlayer().getPlayerId().id())
        );

        logger.info("Publishing GameStarted event for game instance {}", game.getGameId().id());

        rabbitTemplate.convertAndSend(
                RabbitMQTopology.EXCHANGE_NAME,
                RabbitMQTopology.GAME_STARTED_ROUTING_KEY,
                event
        );
    }

    public void publishGameFinished(Game game) {
        UUID winnerId = null;
        if (game.getGameStatus() == GameStatus.FIRST_PLAYER_WIN) {
            winnerId = game.getBlackPlayer().getPlayerId().id();
        } else if (game.getGameStatus() == GameStatus.SECOND_PLAYER_WIN) {
            winnerId = game.getWhitePlayer().getPlayerId().id();
        }

        GameFinishedEvent event = new GameFinishedEvent(
                UUID.randomUUID(),
                game.getEndTime() != null ? game.getEndTime() : LocalDateTime.now(),
                game.getLobbyId(),
                game.getGameId().id(),
                null,
                winnerId,
                game.getGameStatus().name()
        );

        logger.info("Publishing GameFinished event for game {} with result {}",
                game.getGameId().id(), game.getGameStatus().name());

        rabbitTemplate.convertAndSend(
                RabbitMQTopology.EXCHANGE_NAME,
                RabbitMQTopology.GAME_FINISHED_ROUTING_KEY,
                event
        );
    }


    public void publishGameRegistration() {
        GameRegisteredEvent event = new GameRegisteredEvent(
                UUID.randomUUID(),
                LocalDateTime.now(),
                reversiGameId,
                "Reversi",
                "Strategic board game also known as Othello",
                BigDecimal.valueOf(150),
                "http://localhost:5175",
                2,
                2,
                "https://example.com/images/reversi-banner.png",
                "https://example.com/images/reversi-display.png",
                new String[]{
                        "https://example.com/images/reversi-screenshot-1.png",
                        "https://example.com/images/reversi-screenshot-2.png"
                },
                new String[]{
                        "Java 17+",
                        "Modern web browser",
                        "Internet connection"
                },
                new String[]{
                        "Online multiplayer",
                        "Classic 8x8 Reversi board",
                        "Ranked matches",
                        "Achievements system"
                },
                "Big Man Game Studios",
                LocalDateTime.of(2024, 11, 1, 0, 0),
                List.of(
                        new GameAchievementDto(
                                "Let the world just pass me by...",
                                "Win a Reversi match under 20 minutes!",
                                "https://i.pinimg.com/736x/f7/e2/22/f7e222b8be3bfc3778dacd58888f2c53.jpg",
                                1000
                        ),
                        new GameAchievementDto(
                                "First Flip",
                                "Win your first Reversi game",
                                "https://example.com/icons/first-flip.png",
                                100
                        ),
                        new GameAchievementDto(
                                "Corner Master",
                                "Capture all four corners in a single game",
                                "https://example.com/icons/corners.png",
                                300
                        )
                )
        );

        logger.info("Publishing GameRegistered event for Reversi (id={})", reversiGameId);

        rabbitTemplate.convertAndSend(
                RabbitMQTopology.EXCHANGE_NAME,
                RabbitMQTopology.GAME_REGISTERED_ROUTING_KEY,
                event
        );
    }
}