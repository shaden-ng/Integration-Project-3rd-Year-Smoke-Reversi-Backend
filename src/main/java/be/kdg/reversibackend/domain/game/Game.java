package be.kdg.reversibackend.domain.game;

import be.kdg.reversibackend.domain.Disc;
import be.kdg.reversibackend.domain.player.PlayerId;
import be.kdg.reversibackend.domain.ReversiBoard;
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
    private PlayerId blackPlayer;
    private PlayerId whitePlayer;
    private Disc currentTurn;
    private GameStatus gameStatus;
    private int consecutivePasses;  // If both players pass consecutively, the game ends because no further moves are possible.
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Game(GameId gameId, UUID lobbyId, ReversiBoard board, PlayerId blackPlayer, PlayerId whitePlayer, LocalDateTime startTime) { //only for creating a new game
        this.gameId = gameId;
        this.lobbyId = lobbyId;
        this.board = board;
        this.blackPlayer = blackPlayer;
        this.whitePlayer = whitePlayer;
        this.startTime = startTime;
    }
}
