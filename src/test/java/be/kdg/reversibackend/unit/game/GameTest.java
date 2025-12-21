package be.kdg.reversibackend.unit.game;

import be.kdg.reversibackend.domain.Disc;
import be.kdg.reversibackend.domain.board.ReversiBoard;
import be.kdg.reversibackend.domain.board.ReversiBoardId;
import be.kdg.reversibackend.domain.exceptions.InvalidMoveException;
import be.kdg.reversibackend.domain.game.Game;
import be.kdg.reversibackend.domain.game.GameId;
import be.kdg.reversibackend.domain.game.GameStatus;
import be.kdg.reversibackend.domain.player.Player;
import be.kdg.reversibackend.domain.player.PlayerId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.shaded.com.fasterxml.jackson.core.JsonProcessingException;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    private Player player1;
    private Player player2;
    private GameId gameId;
    private UUID lobbyId;
    private ReversiBoardId boardId;
    private Game game;
    private ObjectMapper mapper;

    @BeforeEach
    void setup() {
        PlayerId player1Id = new PlayerId(UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"));
        PlayerId player2Id = new PlayerId(UUID.fromString("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb"));
        player1 = new Player(player1Id, "TestPlayer1", Disc.BLACK, false);
        player2 = new Player(player2Id, "TestPlayer2", Disc.WHITE, false);
        gameId = new GameId(UUID.fromString("11111111-1111-1111-1111-111111111111"));
        lobbyId = UUID.fromString("22222222-2222-2222-2222-222222222222");
        boardId = new ReversiBoardId(UUID.fromString("33333333-3333-3333-3333-333333333333"));
        mapper = new ObjectMapper();
    }

    @Test
    void makeMove_validMove() throws JsonProcessingException {
        //Arrange
        String jsonBoard = """
                [["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","BLACK","WHITE","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","WHITE","BLACK","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"]]
                """;

        Disc[][] board = mapper.readValue(jsonBoard, Disc[][].class);
        int[][] directions = new int[][]{{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
        ReversiBoard gameState = new ReversiBoard(boardId, board, directions);
        game = new Game(gameId, lobbyId, gameState, player1, player2);
        Map<Disc, Integer> before = game.getScores();
        int beforeTotal = totalDiscs(before);

        //Act
        game.makeMove(player1, 2, 4);
        Map<Disc, Integer> after = game.getScores();
        int afterTotal = totalDiscs(after);

        //Assert
        assertEquals(Disc.WHITE, game.getCurrentTurn());
        assertTrue(afterTotal > beforeTotal);
        assertEquals(5, afterTotal);
        assertEquals(gameId, game.getGameId());
        assertEquals(player1, game.getBlackPlayer());
        assertEquals(player2, game.getWhitePlayer());
        assertEquals(lobbyId, game.getLobbyId());
        assertEquals(GameStatus.IN_PROGRESS, game.getGameStatus());
        assertEquals(0, game.getConsecutivePasses());
    }

    @Test
    void makeMove_ShouldThrowInvalidMove_CellIsNotEmpty() throws JsonProcessingException {
        //Arrange
        String jsonBoard = """
                [["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","BLACK","WHITE","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","WHITE","BLACK","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"]]
                """;

        Disc[][] board = mapper.readValue(jsonBoard, Disc[][].class);
        int[][] directions = new int[][]{{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
        ReversiBoard gameState = new ReversiBoard(boardId, board, directions);
        game = new Game(gameId, lobbyId, gameState, player1, player2);
        Map<Disc, Integer> before = game.getScores();
        int beforeTotal = totalDiscs(before);

        //Act
        Map<Disc, Integer> after = game.getScores();
        int afterTotal = totalDiscs(after);

        //Assert
        assertThrows(InvalidMoveException.class, () -> game.makeMove(player1, 3, 3));
        assertEquals(Disc.BLACK, game.getCurrentTurn());
        assertEquals(afterTotal, beforeTotal);
        assertEquals(4, afterTotal);
        assertEquals(gameId, game.getGameId());
        assertEquals(player1, game.getBlackPlayer());
        assertEquals(player2, game.getWhitePlayer());
        assertEquals(lobbyId, game.getLobbyId());
        assertEquals(GameStatus.IN_PROGRESS, game.getGameStatus());
        assertEquals(0, game.getConsecutivePasses());
    }

    @Test
    void pass_ShouldPassTurn() throws JsonProcessingException {
        //Arrange
        //On this state the next turn is white and should pass
        String jsonBoard = """
                [["BLACK","BLACK","BLACK","BLACK","BLACK","BLACK","BLACK","BLACK"],
                 ["BLACK","BLACK","WHITE","WHITE","WHITE","WHITE","BLACK","WHITE"],
                 ["BLACK","WHITE","BLACK","WHITE","WHITE","BLACK","WHITE","WHITE"],
                 ["EMPTY","WHITE","WHITE","WHITE","WHITE","WHITE","WHITE","WHITE"],
                 ["WHITE","WHITE","BLACK","BLACK","BLACK","WHITE","WHITE","WHITE"],
                 ["WHITE","WHITE","BLACK","WHITE","WHITE","BLACK","BLACK","WHITE"],
                 ["BLACK","BLACK","WHITE","BLACK","BLACK","BLACK","BLACK","WHITE"],
                 ["BLACK","BLACK","BLACK","BLACK","BLACK","BLACK","BLACK","WHITE"]]
                """;


        Disc[][] board = mapper.readValue(jsonBoard, Disc[][].class);
        int[][] directions = new int[][]{{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
        ReversiBoard gameState = new ReversiBoard(boardId, board, directions);
        game = new Game(gameId, lobbyId, gameState, player1, player2, Map.of(Disc.BLACK,33, Disc.WHITE, 30), Disc.WHITE, GameStatus.IN_PROGRESS, 0, LocalDateTime.now(), null);

        //act
        game.pass(player2);

        //assert
        assertEquals(Disc.BLACK, game.getCurrentTurn());
        assertTrue(game.getScores().get(Disc.BLACK) > game.getScores().get(Disc.WHITE));
        assertEquals(30, game.getScores().get(Disc.WHITE));
        assertEquals(33, game.getScores().get(Disc.BLACK));
        assertEquals(gameId, game.getGameId());
        assertEquals(player1, game.getBlackPlayer());
        assertEquals(player2, game.getWhitePlayer());
        assertEquals(lobbyId, game.getLobbyId());
        assertEquals(GameStatus.IN_PROGRESS, game.getGameStatus());
        assertEquals(1, game.getConsecutivePasses());
    }

    @Test
    void pass_ShouldThrowInvalidMoveIFThereIsAPossibleMove() throws JsonProcessingException {
        //Arrange
        String jsonBoard = """
                [["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","BLACK","WHITE","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","WHITE","BLACK","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],
                 ["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"]]
                """;

        Disc[][] board = mapper.readValue(jsonBoard, Disc[][].class);
        int[][] directions = new int[][]{{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
        ReversiBoard gameState = new ReversiBoard(boardId, board, directions);
        game = new Game(gameId, lobbyId, gameState, player1, player2, Map.of(Disc.BLACK,2, Disc.WHITE, 2), Disc.BLACK, GameStatus.IN_PROGRESS, 0, LocalDateTime.now(), null);

        //act

        //assert
        assertThrows(InvalidMoveException.class, () -> game.pass(player1));
        assertEquals(Disc.BLACK, game.getCurrentTurn());
        assertSame(game.getScores().get(Disc.BLACK), game.getScores().get(Disc.WHITE));
        assertEquals(2, game.getScores().get(Disc.WHITE));
        assertEquals(2, game.getScores().get(Disc.BLACK));
        assertEquals(gameId, game.getGameId());
        assertEquals(player1, game.getBlackPlayer());
        assertEquals(player2, game.getWhitePlayer());
        assertEquals(lobbyId, game.getLobbyId());
        assertEquals(GameStatus.IN_PROGRESS, game.getGameStatus());
        assertEquals(0, game.getConsecutivePasses());
    }

    @Test
    void endGame_shouldEndGameWhenNoMoreEmptyCells() throws JsonProcessingException {
        //Arrange
        //On this state the board is full and game should end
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
        ReversiBoard gameState = new ReversiBoard(boardId, board, directions);
        game = new Game(gameId, lobbyId, gameState, player1, player2, Map.of(Disc.BLACK,39, Disc.WHITE, 25), Disc.WHITE, GameStatus.IN_PROGRESS, 1, LocalDateTime.now(), null);

        //act
        game.makeMove(player2, 2,3);

        //assert
        assertTrue(game.getScores().get(Disc.BLACK) > game.getScores().get(Disc.WHITE));
        assertEquals(39, game.getScores().get(Disc.BLACK));
        assertEquals(25, game.getScores().get(Disc.WHITE));
        assertEquals(gameId, game.getGameId());
        assertEquals(player1, game.getBlackPlayer());
        assertEquals(player2, game.getWhitePlayer());
        assertEquals(lobbyId, game.getLobbyId());
        assertEquals(GameStatus.FIRST_PLAYER_WIN, game.getGameStatus());
        assertEquals(2, game.getConsecutivePasses());
    }

    private int totalDiscs(Map<Disc, Integer> scores) {
        return scores.get(Disc.BLACK) + scores.get(Disc.WHITE);
    }
}