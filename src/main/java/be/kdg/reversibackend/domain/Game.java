package be.kdg.reversibackend.domain;

import org.jmolecules.ddd.annotation.AggregateRoot;

import java.time.LocalDateTime;
import java.util.UUID;

@AggregateRoot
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
}
