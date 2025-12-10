package be.kdg.reversibackend.infrastructure.board;

import be.kdg.reversibackend.domain.board.ReversiBoard;
import be.kdg.reversibackend.domain.board.ReversiBoardRepository;
import be.kdg.reversibackend.infrastructure.board.jpa.JpaBoardRepository;
import be.kdg.reversibackend.infrastructure.board.jpa.JpaBoardEntity;
import org.springframework.stereotype.Repository;

@Repository
public class DbBoardRepository implements ReversiBoardRepository {
    private final JpaBoardRepository jpaBoardRepository;

    public DbBoardRepository(JpaBoardRepository jpaBoardRepository) {
        this.jpaBoardRepository = jpaBoardRepository;
    }

    @Override
    public void addBoard(ReversiBoard board) {
        JpaBoardEntity jpaBoardEntity = JpaBoardEntity.fromDomain(board);
        jpaBoardRepository.save(jpaBoardEntity);
    }
}
