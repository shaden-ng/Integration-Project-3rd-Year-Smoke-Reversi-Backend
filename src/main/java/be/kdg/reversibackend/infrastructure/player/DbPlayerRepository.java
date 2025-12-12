package be.kdg.reversibackend.infrastructure.player;

import be.kdg.reversibackend.domain.player.Player;
import be.kdg.reversibackend.domain.player.PlayerId;
import be.kdg.reversibackend.domain.player.PlayerRepository;
import be.kdg.reversibackend.infrastructure.game.jpa.JpaGameRepository;
import be.kdg.reversibackend.infrastructure.player.jpa.JpaPlayerEntity;
import be.kdg.reversibackend.infrastructure.player.jpa.JpaPlayerRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class DbPlayerRepository implements PlayerRepository {
    private final JpaPlayerRepository jpaPlayerRepository;

    public DbPlayerRepository(JpaPlayerRepository jpaPlayerRepository) {
        this.jpaPlayerRepository = jpaPlayerRepository;
    }

    @Override
    public Optional<Player> getPlayer(PlayerId playerId) {
        return jpaPlayerRepository.findById(playerId.id()).map(JpaPlayerEntity::toDomain);
    }
}
