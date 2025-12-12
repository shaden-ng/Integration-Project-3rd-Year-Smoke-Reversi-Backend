package be.kdg.reversibackend.infrastructure.RabbitMQ;

import be.kdg.reversibackend.application.*;
import be.kdg.reversibackend.domain.*;
import be.kdg.reversibackend.domain.game.Game;
import be.kdg.reversibackend.domain.player.*;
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
    private final PlayerService playerService;
    private final GameEventPublisher gameEventPublisher;

    public GameEventListener(GameService gameService, PlayerService playerService, GameEventPublisher gameEventPublisher) {
        this.gameService = gameService;
        this.playerService = playerService;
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

            Player player1 = playerService.createPlayer(event.playerName(), Disc.BLACK);
            Player player2 = playerService.createPlayer(event.playerName(), Disc.WHITE);

            Game game = gameService.addGame(
                    player1.getPlayerId().id(),
                    player2.getPlayerId().id()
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