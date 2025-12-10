package be.kdg.reversibackend.domain.game;

import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository {
    void addGame(Game game);
}
