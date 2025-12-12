package be.kdg.reversibackend.domain.game;

import be.kdg.reversibackend.domain.Disc;
import be.kdg.reversibackend.domain.board.ReversiBoard;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.time.LocalDateTime;
import java.util.UUID;

@AggregateRoot
@Getter
@AllArgsConstructor
public class Game {
    private GameId gameId;
    private UUID lobbyId;
    private ReversiBoard board;
    private UUID blackPlayer;
    private UUID whitePlayer;
    private Disc currentTurn;
    private GameStatus gameStatus;
    private int consecutivePasses;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Game(GameId gameId, UUID lobbyId, ReversiBoard board,UUID blackPlayer, UUID whitePlayer) {
        this.gameId = gameId;
        this.lobbyId = lobbyId;
        this.board = board;
        this.blackPlayer = blackPlayer;
        this.whitePlayer = whitePlayer;
        this.currentTurn = Disc.BLACK;
        this.gameStatus = GameStatus.IN_PROGRESS;
        this.startTime = LocalDateTime.now();
        this.endTime = null;
    }

    //TODO create player entity player1 is black and player2 is white and get the lobby
}
