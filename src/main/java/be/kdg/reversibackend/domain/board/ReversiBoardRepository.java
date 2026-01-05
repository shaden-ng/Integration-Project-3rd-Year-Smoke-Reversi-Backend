package be.kdg.reversibackend.domain.board;

import org.springframework.stereotype.Repository;


@Repository
public interface ReversiBoardRepository {
    void addBoard(ReversiBoard board);
}
