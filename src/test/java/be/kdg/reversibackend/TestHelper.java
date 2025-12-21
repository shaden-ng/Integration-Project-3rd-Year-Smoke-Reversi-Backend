package be.kdg.reversibackend;

import be.kdg.reversibackend.domain.Disc;
import be.kdg.reversibackend.domain.game.Game;
import be.kdg.reversibackend.domain.game.GameStatus;
import be.kdg.reversibackend.infrastructure.board.jpa.JpaBoardEntity;
import be.kdg.reversibackend.infrastructure.game.jpa.JpaGameEntity;
import be.kdg.reversibackend.infrastructure.game.jpa.JpaGameRepository;
import be.kdg.reversibackend.infrastructure.player.jpa.JpaPlayerEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.testcontainers.shaded.com.fasterxml.jackson.core.JsonProcessingException;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Component
public class TestHelper {
    @Autowired
    private JpaGameRepository jpaGameRepository;

    public Game saveGame() throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();

        String jsonBoard = """
                [["BLACK","BLACK","BLACK","BLACK","BLACK","BLACK","BLACK","BLACK"],
                 ["BLACK","BLACK","BLACK","WHITE","WHITE","WHITE","BLACK","WHITE"],
                 ["BLACK","BLACK","BLACK","WHITE","WHITE","BLACK","WHITE","WHITE"],
                 ["BLACK","WHITE","WHITE","WHITE","WHITE","WHITE","WHITE","WHITE"],
                 ["BLACK","BLACK","BLACK","BLACK","BLACK","WHITE","WHITE","WHITE"],
                 ["BLACK","WHITE","BLACK","WHITE","WHITE","BLACK","BLACK","WHITE"],
                 ["BLACK","BLACK","WHITE","BLACK","BLACK","BLACK","BLACK","WHITE"],
                 ["BLACK","BLACK","BLACK","BLACK","BLACK","BLACK","BLACK","WHITE"]]
                """;

        Disc[][] board = mapper.readValue(jsonBoard, Disc[][].class);
        int[][] directions = new int[][]{{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
        JpaPlayerEntity jpaPlayer1Entity = new JpaPlayerEntity(UUID.randomUUID(), "TestPlayer1", "BLACK", false);
        JpaPlayerEntity jpaPlayer2Entity = new JpaPlayerEntity(UUID.randomUUID(), "TestPlayer2", "BLACK", false);

        JpaBoardEntity jpaBoardEntity = new JpaBoardEntity(UUID.randomUUID(), board, directions);
        JpaGameEntity gameEntity = new JpaGameEntity(UUID.randomUUID(), UUID.randomUUID(), jpaBoardEntity, jpaPlayer1Entity, jpaPlayer2Entity, Map.of(Disc.BLACK,2, Disc.WHITE, 2), Disc.BLACK, GameStatus.IN_PROGRESS, 0, LocalDateTime.now(), null);
        jpaGameRepository.save(gameEntity);
        return gameEntity.toDomain();
    }

    public void cleanUp() {
        jpaGameRepository.deleteAll();
    }

}
