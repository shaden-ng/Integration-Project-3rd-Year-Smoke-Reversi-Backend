package be.kdg.reversibackend.infrastructure.game.jpa;

import be.kdg.reversibackend.domain.*;
import be.kdg.reversibackend.domain.game.Game;
import be.kdg.reversibackend.domain.game.GameId;
import be.kdg.reversibackend.domain.game.GameStatus;
import be.kdg.reversibackend.infrastructure.board.jpa.JpaBoardEntity;
import be.kdg.reversibackend.infrastructure.player.jpa.JpaPlayerEntity;
import jakarta.persistence.*;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "games")
@AggregateRoot
public class JpaGameEntity {
    @Id
    private UUID gameId;
    @Column(nullable = false)
    private UUID lobbyId;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "board_id", nullable = false)
    private JpaBoardEntity board;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "black_player", nullable = false)
    private JpaPlayerEntity blackPlayer;
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "white_player", nullable = false)
    private JpaPlayerEntity whitePlayer;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "game_scores", joinColumns = @JoinColumn(name = "game_id"))
    @MapKeyColumn(name = "disc")
    @Column(name = "score")
    @Enumerated(EnumType.STRING)
    private Map<Disc, Integer> scores = new HashMap<>();

    @Enumerated(EnumType.STRING)
    private Disc currentTurn;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private GameStatus gameStatus;
    private int consecutivePasses;  // If both players pass consecutively, the game ends because no further moves are possible.
    @Column(nullable = false)
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public JpaGameEntity(UUID gameId, UUID lobbyId, JpaBoardEntity board, JpaPlayerEntity blackPlayer, JpaPlayerEntity whitePlayer, Map<Disc, Integer> scores, Disc currentTurn, GameStatus gameStatus, int consecutivePasses, LocalDateTime startTime, LocalDateTime endTime) {
        this.gameId = gameId;
        this.lobbyId = lobbyId;
        this.board = board;
        this.blackPlayer = blackPlayer;
        this.whitePlayer = whitePlayer;
        this.scores = scores;
        this.currentTurn = currentTurn;
        this.gameStatus = gameStatus;
        this.consecutivePasses = consecutivePasses;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    protected JpaGameEntity() {}

    public static JpaGameEntity fromDomain(Game game) {
//        String boardState = game.getBoard().encodeBoardState();

        JpaGameEntity entity = new JpaGameEntity(
                game.getGameId().id(),
                game.getLobbyId(),
                JpaBoardEntity.fromDomain(game.getBoard()),
                JpaPlayerEntity.fromDomain(game.getBlackPlayer()),
                JpaPlayerEntity.fromDomain(game.getWhitePlayer()),
                game.getScores(),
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
                board.toDomain(),
                blackPlayer.toDomain(),
                whitePlayer.toDomain(),
                scores,
                currentTurn,
                gameStatus,
                consecutivePasses,
                startTime,
                endTime
        );
    }
}
