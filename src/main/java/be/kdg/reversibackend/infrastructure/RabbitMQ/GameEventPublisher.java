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
                game.getLobbyId(),
                reversiGameId,
                game.getGameId().id(),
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
                1,
                2,
                "https://www.nintendo.com/eu/media/images/10_share_images/games_15/nintendo_switch_download_software_1/2x1_NSwitchDS_HolaReversi_image1600w.jpg",
                "https://www.spielen.de/cache/uploads/image/65868/5ef5cf2ba083c_largeRl.jpeg",

                new String[]{"https:ogleusercontent.com/pIA_lXlHoV1DmyPNDtF3Ncz7ARDk7vf9WYPrLwufJkppkWs-eixQ1T14qIXsrH-M8Po", "https://media.istockphoto.com/id/2183504603/vector/othello-background-material.jpg?s=612x612&w=0&k=20&c=1zUI2SqFqDbMqNmBV5Ijj2ixu6nmCEm_WspAO9Cz4Zc=", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSt8qPrOfsovDPUT0trm-Z3FneKibCr0O97aw&s"},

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
                "Smoke devs",
                LocalDateTime.of(2004, Month.SEPTEMBER,9,5,30),
                false,
                List.of(
                        new GameAchievementDto(
                                "Let the world just pass me by...",
                                "Win a Reversi match under 20 minutes!",
                                "https://i.pinimg.com/736x/f7/e2/22/f7e222b8be3bfc3778dacd58888f2c53.jpg",
                                1000,
                                "TIME_BASED",
                                "{\"maxDurationMinutes\": 1200}",
                                false
                        ),
                        new GameAchievementDto(
                                "First Flip",
                                "Win your first Reversi game",
                                "https://example.com/icons/first-flip.png",
                                100,
                                "WIN_COUNT",
                                "{\"targetWinCount\": 1}",
                                true
                        ),
                        new GameAchievementDto(
                                "Corner Master",
                                "Capture all four corners in a single game",
                                "https://example.com/icons/corners.png",
                                300,
                                "CUSTOM_PATTERN",
                                "{\"cornersCaptured\": 4}",
                                false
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