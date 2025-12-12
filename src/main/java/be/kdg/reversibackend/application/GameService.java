package be.kdg.reversibackend.application;

import be.kdg.reversibackend.domain.board.ReversiBoard;
import be.kdg.reversibackend.domain.exceptions.NotFoundException;
import be.kdg.reversibackend.domain.game.Game;
import be.kdg.reversibackend.domain.game.GameId;
import be.kdg.reversibackend.domain.game.GameRepository;
import be.kdg.reversibackend.domain.player.Player;
import be.kdg.reversibackend.domain.player.PlayerId;
import be.kdg.reversibackend.infrastructure.board.DbBoardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class GameService {
    private final GameRepository dbGameRepository;
    private final BoardService boardService;
    private final PlayerService playerService;

    public GameService(GameRepository dbGameRepository, BoardService boardService, PlayerService playerService) {
        this.dbGameRepository = dbGameRepository;
        this.boardService = boardService;
        this.playerService = playerService;
    }

    public Game addGame(UUID player1Id, UUID player2Id) {
        // Create new board in db
        ReversiBoard board = boardService.createBoard();

        Player player1 = playerService.getPlayer(new PlayerId(player1Id));
        Player player2 = playerService.getPlayer(new PlayerId(player2Id));

        GameId gameId = new GameId(UUID.randomUUID());
        UUID lobbyId = UUID.randomUUID(); //TODO ask sean why and how
        Game game = new Game(gameId, lobbyId, board, player1, player2);

        dbGameRepository.addGame(game);
        return game;
    }

    public Game getGame(final GameId gameId) {
        return dbGameRepository.getGame(gameId).orElseThrow(() -> new NotFoundException("Game Not Found with id: " + gameId));
    }

//    public Game makeMove(PlayerId playerId, int row, int column) { //todo i think player disc needs to be first set to turn disc in board (player1 = black)
//        Player player = playerService.getPlayer(playerId);
//        Game game = dbGameRepository.getActiveGameByPlayer(player);
//        game.makeMove(player, row, column);
//        dbGameRepository.save(game);
//        return game;
//    }
}
