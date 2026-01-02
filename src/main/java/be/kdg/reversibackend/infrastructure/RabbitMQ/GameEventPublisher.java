package be.kdg.reversibackend.infrastructure.RabbitMQ;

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
import java.util.*;

@Component
public class GameEventPublisher {
    private static final Logger logger = LoggerFactory.getLogger(GameEventPublisher.class);

    private final RabbitTemplate rabbitTemplate;
    private final UUID reversiGameId;
    private final String reversiFrontendUrl;

    public GameEventPublisher(RabbitTemplate rabbitTemplate, @Value("${game.id}") UUID reversiGameId,@Value("${GAME_FRONTEND_URL}") String reversiFrontendUrl) {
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
                "Classic Reversi game",
                BigDecimal.valueOf(100),
                reversiFrontendUrl,
                2,
                2
        );

        logger.info("Publishing GameRegistered event for Reversi (id={})", reversiGameId);

        rabbitTemplate.convertAndSend(
                RabbitMQTopology.EXCHANGE_NAME,
                RabbitMQTopology.GAME_REGISTERED_ROUTING_KEY,
                event
        );
    }
}