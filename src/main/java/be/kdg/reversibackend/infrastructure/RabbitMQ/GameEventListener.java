package be.kdg.reversibackend.infrastructure.RabbitMQ;

import be.kdg.reversibackend.application.GameService;
import be.kdg.reversibackend.domain.game.Game;
import be.kdg.reversibackend.infrastructure.RabbitMQ.config.RabbitMQTopology;
import be.kdg.reversibackend.infrastructure.RabbitMQ.events.StartGameRequestEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class GameEventListener {
    private static final Logger logger = LoggerFactory.getLogger(GameEventListener.class);

    private final GameService gameService;
    private final GameEventPublisher gameEventPublisher;

    public GameEventListener(GameService gameService, GameEventPublisher gameEventPublisher) {
        this.gameService = gameService;
        this.gameEventPublisher = gameEventPublisher;
    }

    @RabbitListener(queues = RabbitMQTopology.START_GAME_REQUEST_QUEUE)
    public void handleStartGameRequest(StartGameRequestEvent event) {
        logger.info("Received StartGameRequest for lobby {} with {} players",
                event.lobbyId(), event.playerIds().size());

        try {
            if (event.playerIds().size() != 2) {
                logger.error("Invalid number of players for lobby {}: expected 2, got {}",
                        event.lobbyId(), event.playerIds().size());
                return;
            }

            Game game = gameService.addGame(
                    event.playerIds().get(0),
                    event.playerIds().get(1)
            );

            logger.info("Successfully created game {} for lobby {}",
                    game.getGameId().id(), event.lobbyId());

            gameEventPublisher.publishGameStarted(game);

        } catch (Exception e) {
            logger.error("Failed to create game for lobby {}: {}",
                    event.lobbyId(), e.getMessage(), e);
        }
    }
}