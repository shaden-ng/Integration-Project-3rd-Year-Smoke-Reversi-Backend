package be.kdg.reversibackend.infrastructure.jpa;

import be.kdg.reversibackend.domain.*;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.time.LocalDateTime;
import java.util.UUID;

@AggregateRoot
@AllArgsConstructor
@Table(name = "games")
public class JpaGameEntity {
    @Id
    private UUID gameId;
    private UUID lobbyId;
    private JpaReversiBoard board;
    private UUID blackPlayer;
    private UUID whitePlayer;

    @Enumerated(EnumType.STRING)
    private Disc currentTurn;
    @Enumerated(EnumType.STRING)
    private GameStatus gameStatus;
    private int consecutivePasses;  // If both players pass consecutively, the game ends because no further moves are possible.
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public static JpaGameEntity fromDomain(Game game) {
//        String boardState = game.getBoard().encodeBoardState();

        JpaGameEntity entity = new JpaGameEntity(
                game.getGameId().id(),
                game.getLobbyId(),
                game.getBoard(),
                game.getBlackPlayer().id(),
                game.getWhitePlayer().id(),
                game.getCurrentTurn(),
                game.getGameStatus(),
                game.getConsecutivePasses(),
                game.getStartTime(),
                game.getEndTime()
        );

//        entity.setEndTime(game.getEndTime());
        return entity;
    }

    public Game toDomain() {
        return new Game(
                new GameId(gameId),
                lobbyId,
                board,
                new PlayerId(blackPlayer),
                new PlayerId(whitePlayer),
                currentTurn,
                gameStatus,
                consecutivePasses,
                startTime,
                endTime
        );
    }
}
