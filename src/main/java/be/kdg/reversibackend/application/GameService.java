package be.kdg.reversibackend.application;

import be.kdg.reversibackend.api.dto.ai.AiPlayerRequest;
import be.kdg.reversibackend.api.dto.ai.AiPlayerResponse;
import be.kdg.reversibackend.domain.Disc;
import be.kdg.reversibackend.domain.board.ReversiBoard;
import be.kdg.reversibackend.domain.exceptions.AiPlayerException;
import be.kdg.reversibackend.domain.exceptions.NotFoundException;
import be.kdg.reversibackend.domain.game.Game;
import be.kdg.reversibackend.domain.game.GameId;
import be.kdg.reversibackend.domain.game.GameRepository;
import be.kdg.reversibackend.domain.game.GameStatus;
import be.kdg.reversibackend.domain.player.Player;
import be.kdg.reversibackend.domain.player.PlayerId;
import be.kdg.reversibackend.infrastructure.RabbitMQ.GameEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class GameService {
    private final GameRepository dbGameRepository;
    private final BoardService boardService;
    private final PlayerService playerService;
    private final AiPlayerService aiPlayerService;
    private final GameEventPublisher eventPublisher;

    public GameService(GameRepository dbGameRepository, BoardService boardService, PlayerService playerService, AiPlayerService aiPlayerService, GameEventPublisher eventPublisher) {
        this.dbGameRepository = dbGameRepository;
        this.boardService = boardService;
        this.playerService = playerService;
        this.aiPlayerService = aiPlayerService;
        this.eventPublisher = eventPublisher;
    }

    //for stand alone 1v1 game only !!!!
    public Game addGame() {
        // Create new board in db
        ReversiBoard board = boardService.createBoard();

        Player player1 = playerService.getPlayer(new PlayerId(UUID.fromString("11111111-1111-0000-0000-000000000001")));
        Player player2 = playerService.getPlayer(new PlayerId(UUID.fromString("22222222-2222-0000-0000-000000000002")));

        GameId gameId = new GameId(UUID.randomUUID());
        Game game = new Game(gameId, null, board, player1, player2);

        dbGameRepository.addGame(game);
        return game;
    }

    //for stand alone 1v1 game only !!!!
    public Game addGameAgainstAi(UUID playerId) {
        ReversiBoard board = boardService.createBoard();
        Player player1 = playerService.getPlayer(new PlayerId(playerId));
        Player player2 = playerService.createPlayer("Computer", Disc.WHITE, true); //ai player

        GameId gameId = new GameId(UUID.randomUUID());
        Game game = new Game(gameId, null, board, player1, player2);

        dbGameRepository.addGame(game);
        return game;
    }


    public Game addGameFromPlatform(UUID lobbyId, UUID player1Id, UUID player2Id) {
        // Create new board in db
        ReversiBoard board = boardService.createBoard();

        Player player1 = playerService.getPlayer(new PlayerId(player1Id));
        Player player2 = playerService.getPlayer(new PlayerId(player2Id));

        GameId gameId = new GameId(UUID.randomUUID());
        Game game = new Game(gameId, lobbyId, board, player1, player2);

        dbGameRepository.addGame(game);
        return game;
    }

    public Game addGameAgainstAiFromPlatform(UUID lobbyId, UUID playerId) {
        ReversiBoard board = boardService.createBoard();
        Player player1 = playerService.getPlayer(new PlayerId(playerId));
        Player player2 = playerService.createPlayer("Computer", Disc.WHITE, true); //ai player

        GameId gameId = new GameId(UUID.randomUUID());
        Game game = new Game(gameId, lobbyId, board, player1, player2);

        dbGameRepository.addGame(game);
        return game;
    }

    public Game getGame(final GameId gameId) {
        return dbGameRepository.getGame(gameId).orElseThrow(() -> new NotFoundException("Game Not Found with id: " + gameId));
    }

    public Game makeMove(GameId gameId, PlayerId playerId, int row, int column) { //todo check after frontend linked if correct implementation (rules)
        Player player = playerService.getPlayer(playerId);
        Game game = dbGameRepository.getGame(gameId).orElseThrow(() -> new NotFoundException("Game Not Found with id: " + gameId));
        game.makeMove(player, row, column);
        dbGameRepository.save(game);

        if (game.getGameStatus() != GameStatus.IN_PROGRESS) {
            eventPublisher.publishGameFinished(game);
        }

        return game;
    }

    public Game makeAiMove(UUID id) {
        GameId gameId = new GameId(id);
        Game game = dbGameRepository.getGame(gameId).orElseThrow(() -> new NotFoundException("Game Not Found with id: " + gameId));

        Player aiPlayer = game.getAiPlayer().orElseThrow(() -> new AiPlayerException("No Ai Player found in this game"));
        AiPlayerRequest aiRequest = AiPlayerRequest.fromDomain(game, aiPlayer.getDisc());
        AiPlayerResponse aiResponse = aiPlayerService.getAiMove(aiRequest);

        game.makeMove(aiPlayer, aiResponse.row(), aiResponse.column());
        dbGameRepository.save(game);
        return game;
    }

    public Game forfeitGame(GameId gameId, PlayerId playerId) {
        Player player = playerService.getPlayer(playerId);
        Game game = dbGameRepository.getGame(gameId).orElseThrow(() -> new NotFoundException("Game Not Found with id: " + gameId));

        game.forfeit(player);
        dbGameRepository.save(game);
        eventPublisher.publishGameFinished(game);

        return game;
    }

    // force end game
    public Game endGame(GameId gameId) {
        Game game = dbGameRepository.getGame(gameId).orElseThrow(() -> new NotFoundException("Game Not Found with id: " + gameId));

        game.forceEnd();
        dbGameRepository.save(game);
        eventPublisher.publishGameFinished(game);

        return game;
    }
}
