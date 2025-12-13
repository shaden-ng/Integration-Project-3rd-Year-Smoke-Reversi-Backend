package be.kdg.reversibackend.infrastructure.game;

import be.kdg.reversibackend.domain.exceptions.NotFoundException;
import be.kdg.reversibackend.domain.game.Game;
import be.kdg.reversibackend.domain.game.GameId;
import be.kdg.reversibackend.domain.game.GameRepository;
import be.kdg.reversibackend.domain.game.GameStatus;
import be.kdg.reversibackend.domain.player.Player;
import be.kdg.reversibackend.infrastructure.game.jpa.JpaGameEntity;
import be.kdg.reversibackend.infrastructure.game.jpa.JpaGameRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class DbGameRepository implements GameRepository {
    private final JpaGameRepository jpaGameRepository;

    public DbGameRepository(JpaGameRepository jpaGameRepository) {
        this.jpaGameRepository = jpaGameRepository;
    }

    @Override
    public void addGame(Game game) {
        JpaGameEntity jpaGameEntity = JpaGameEntity.fromDomain(game);
        jpaGameRepository.save(jpaGameEntity);
    }

    @Override
    public Optional<Game> getGame(GameId gameId) {
        return jpaGameRepository.findById(gameId.id()).map(JpaGameEntity::toDomain);
    }

    @Override
    public void save(Game game) {
        jpaGameRepository.save(JpaGameEntity.fromDomain(game));
    }

    @Override
    public Game getActiveGameByPlayer(Player player) {
        return jpaGameRepository
                .findActiveGameByPlayer(
                        GameStatus.IN_PROGRESS,
                        player.getPlayerId().id()
                )
                .map(JpaGameEntity::toDomain)
                .orElseThrow(() -> new NotFoundException(
                        "No active game found for player " + player.getPlayerId()
                ));
    }
}
