package be.kdg.reversibackend.domain.game;

import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GameRepository {
    void addGame(Game game);
    Optional<Game> getGame(GameId gameId);
    void save(Game game);

}
