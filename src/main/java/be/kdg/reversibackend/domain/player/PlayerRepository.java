package be.kdg.reversibackend.domain.player;

import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlayerRepository {
    Optional<Player> getPlayer(PlayerId playerId);
    Player addPlayer(Player Player);

}
