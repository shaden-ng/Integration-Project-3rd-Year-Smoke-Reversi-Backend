package be.kdg.reversibackend.application;

import be.kdg.reversibackend.domain.board.ReversiBoard;
import be.kdg.reversibackend.domain.exceptions.NotFoundException;
import be.kdg.reversibackend.domain.game.Game;
import be.kdg.reversibackend.domain.game.GameId;
import be.kdg.reversibackend.domain.game.GameRepository;
import be.kdg.reversibackend.infrastructure.board.DbBoardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class GameService {
    private final GameRepository dbGameRepository;
    private final DbBoardRepository dbBoardRepository;

    public GameService(GameRepository dbGameRepository, DbBoardRepository dbBoardRepository) {
        this.dbGameRepository = dbGameRepository;
        this.dbBoardRepository = dbBoardRepository;
    }

    public Game addGame(UUID player1Id, UUID player2Id) {
        ReversiBoard board = new ReversiBoard();
        dbBoardRepository.addBoard(board); // save to DB first

        GameId gameId = new GameId(UUID.randomUUID());
        UUID lobbyId = UUID.randomUUID(); //TODO ask sean why and how
        Game game = new Game(gameId, lobbyId, board, player1Id, player2Id);

        dbGameRepository.addGame(game);
        return game;
    }

    public Game getGame(final GameId gameId) {
        return dbGameRepository.getGame(gameId).orElseThrow(() -> new NotFoundException("Game Not Found with  id: " + gameId));
    }
}
