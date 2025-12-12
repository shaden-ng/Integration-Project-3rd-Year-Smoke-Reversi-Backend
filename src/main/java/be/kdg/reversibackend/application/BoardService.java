package be.kdg.reversibackend.application;

import be.kdg.reversibackend.domain.board.ReversiBoard;
import be.kdg.reversibackend.domain.board.ReversiBoardId;
import be.kdg.reversibackend.domain.game.GameId;
import be.kdg.reversibackend.domain.player.PlayerId;
import be.kdg.reversibackend.infrastructure.board.DbBoardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BoardService {
    private final DbBoardRepository dbBoardRepository;

    public BoardService(DbBoardRepository dbBoardRepository) {
        this.dbBoardRepository = dbBoardRepository;
    }

    public ReversiBoard getBoard(ReversiBoardId boardId) {
        return dbBoardRepository.getBoard(boardId).orElseThrow(() -> new RuntimeException("Board Not Found with id: " + boardId));
    }

    public ReversiBoard createBoard() {
        ReversiBoard board = new ReversiBoard();
        dbBoardRepository.addBoard(board);
        return board;
    }
}
