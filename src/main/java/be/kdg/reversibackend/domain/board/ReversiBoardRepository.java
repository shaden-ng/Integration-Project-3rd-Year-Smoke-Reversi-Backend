package be.kdg.reversibackend.domain.board;

import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReversiBoardRepository {
    void addBoard(ReversiBoard board);

    Optional<ReversiBoard> getBoard(ReversiBoardId boardId);
}
