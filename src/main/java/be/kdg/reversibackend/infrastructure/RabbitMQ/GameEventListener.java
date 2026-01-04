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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GameEventListener {
    private static final Logger logger = LoggerFactory.getLogger(GameEventListener.class);

    private final GameService gameService;
    private final PlayerService playerService;
    private final GameEventPublisher gameEventPublisher;
    private final String gameId;

    public GameEventListener(GameService gameService, PlayerService playerService, GameEventPublisher gameEventPublisher, @Value("${game.id}") String gameId) {
        this.gameService = gameService;
        this.playerService = playerService;
        this.gameEventPublisher = gameEventPublisher;
        this.gameId = gameId;
    }

    @RabbitListener(queues = RabbitMQTopology.START_GAME_REQUEST_QUEUE)
    public void handleStartGameRequest(StartGameRequestEvent event) {
        logger.info("Received StartGameRequest for lobby {} with {} players",
                event.lobbyId(), event.playerIds().size());

        if(!event.catalogGameId().toString().equals(gameId)){
            return;
        }

        try {
            if (event.playerIds().size() > 2) {
                logger.error("Invalid number of players for lobby {}: expected 2, got {}",
                        event.lobbyId(), event.playerIds().size());
                return;
            }

            if (event.playerNames() == null || event.playerNames().isEmpty()) {
                logger.error("Missing or insufficient player names for lobby {}.", event.lobbyId());
                return;
            }

            Player player1;
            Player player2;
            Game game;

            if(event.playerIds().size() == 2) {
                player1 = playerService.createPlayerFromPlatform(new PlayerId(event.playerIds().get(0)), event.playerNames().get(0), Disc.BLACK, false);
                player2 = playerService.createPlayerFromPlatform(new PlayerId(event.playerIds().get(1)), event.playerNames().get(1), Disc.WHITE, false);

                game = gameService.addGameFromPlatform(
                        event.lobbyId(),
                        player1.getPlayerId().id(),
                        player2.getPlayerId().id()
                );

                if (game == null) {
                    logger.error("GameService returned null for game creation in lobby {}", event.lobbyId());
                    return;
                }
                gameEventPublisher.publishGameStarted(game);
                logger.info("Successfully created game {} for lobby {} with mode 'PvP'", game.getGameId().id(), event.lobbyId());

            } else if (event.playerIds().size() == 1) {
                player1 = playerService.createPlayerFromPlatform(new PlayerId(event.playerIds().getFirst()), event.playerNames().getFirst(), Disc.BLACK, false);

                game = gameService.addGameAgainstAiFromPlatform(
                        event.lobbyId(),
                        player1.getPlayerId().id()
                );

                gameEventPublisher.publishGameStarted(game);
                logger.info("Successfully created game {} for lobby {} with mode 'PvNPC'", game.getGameId().id(), event.lobbyId());
            }

        } catch (Exception e) {
            logger.error("Failed to create game for lobby {}: {}",
                    event.lobbyId(), e.getMessage(), e);
        }
    }

}