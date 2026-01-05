package be.kdg.reversibackend.domain.game;

import be.kdg.reversibackend.domain.Disc;
import be.kdg.reversibackend.domain.board.ReversiBoard;
import be.kdg.reversibackend.domain.exceptions.InvalidMoveException;
import be.kdg.reversibackend.domain.player.Player;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@AggregateRoot
@Getter
@AllArgsConstructor
public class Game {
    private GameId gameId;
    private UUID lobbyId;
    private ReversiBoard board;
    private Player blackPlayer;
    private Player whitePlayer;
    private Map<Disc, Integer> scores;
    private Disc currentTurn;
    private GameStatus gameStatus;
    private int consecutivePasses;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Game(GameId gameId, UUID lobbyId, ReversiBoard board, Player blackPlayer, Player whitePlayer) { // only for creating a new game
        this.gameId = gameId;
        this.lobbyId = lobbyId;
        this.board = board;
        this.blackPlayer = blackPlayer;
        this.whitePlayer = whitePlayer;
        this.scores = Map.of(Disc.BLACK,2, Disc.WHITE, 2);
        this.currentTurn = Disc.BLACK; // black is always first
        this.gameStatus = GameStatus.IN_PROGRESS;
        this.startTime = LocalDateTime.now();
        this.endTime = null;
    }

    public void makeMove(Player player, int row, int column) {
        Disc playerDisc = player.getDisc();

        if (playerDisc != currentTurn) {
            throw new InvalidMoveException("Not this player's turn. Current turn is: " + currentTurn.toString());
        }

        if (!board.hasValidMoves(player.getDisc())) {
            pass(player);
            return; // no move should be made
        }

        board.placeDiscAndFlip(playerDisc, row, column);
        consecutivePasses = 0;
        countBoardDiscs();

        if (board.isFull()) {
            endGame();
            return;
        }

        switchTurn();
    }

    private void switchTurn() {
        if (currentTurn == Disc.BLACK) {
            currentTurn = Disc.WHITE;
        } else if (currentTurn == Disc.WHITE) {
            currentTurn = Disc.BLACK;
        }
    }

    public void pass(Player player) {
        if (player.getDisc() != currentTurn) {
            throw new InvalidMoveException("Not this player's turn, current turn is: " + currentTurn.toString());
        }

        if (board.hasValidMoves(currentTurn)) {
            throw new InvalidMoveException("Cannot pass when a valid move exists! Current turn:  " + currentTurn.toString());
        }

        consecutivePasses++;
        if (consecutivePasses >= 2) { // Check if game is over (passes = 2)
            endGame();
            return;
        }

        switchTurn();
    }

    private void endGame() {
        countBoardDiscs();

        if(scores.get(Disc.BLACK) > scores.get(Disc.WHITE)) {
            gameStatus = GameStatus.FIRST_PLAYER_WIN;
        } else if (scores.get(Disc.WHITE) > scores.get(Disc.BLACK)) {
            gameStatus = GameStatus.SECOND_PLAYER_WIN;
        } else if (scores.get(Disc.WHITE).equals(scores.get(Disc.BLACK))) {
            gameStatus = GameStatus.DRAW;
        }else{
            gameStatus = GameStatus.CANCELLED;
        }
        endTime = LocalDateTime.now();
    }

    public void forfeit(Player player) {
        if (gameStatus != GameStatus.IN_PROGRESS) {
            throw new InvalidMoveException("Game is already finished");
        }

        if (player.getDisc() == Disc.BLACK) {
            gameStatus = GameStatus.SECOND_PLAYER_WIN;
        } else {
            gameStatus = GameStatus.FIRST_PLAYER_WIN;
        }

        countBoardDiscs();
        endTime = LocalDateTime.now();
    }

    public void forceEnd() {
        if (gameStatus != GameStatus.IN_PROGRESS) {
            throw new InvalidMoveException("Game is already finished");
        }

        endGame();
    }

    public void countBoardDiscs() {
       this.scores = board.countDiscs();
    }

    public String getWinner() {
        return switch (gameStatus) {
            case FIRST_PLAYER_WIN -> "BLACK";
            case SECOND_PLAYER_WIN -> "WHITE";
            case DRAW -> "DRAW";
            default -> null;
        };
    }

    public Optional<Player> getAiPlayer() {
        if (blackPlayer.isAI()) {
            return Optional.of(blackPlayer);
        } else if (whitePlayer.isAI()) {
            return Optional.of(whitePlayer);
        } else  {
            return Optional.empty();
        }
    }

}
