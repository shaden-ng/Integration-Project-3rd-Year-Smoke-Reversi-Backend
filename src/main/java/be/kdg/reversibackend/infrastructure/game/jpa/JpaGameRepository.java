package be.kdg.reversibackend.infrastructure.game.jpa;

import be.kdg.reversibackend.domain.game.GameStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaGameRepository extends JpaRepository<JpaGameEntity, UUID> {
    @Query("""
    SELECT g FROM JpaGameEntity g
    WHERE g.gameStatus = :status
      AND (g.blackPlayer.id = :playerId OR g.whitePlayer.id = :playerId)
    """)
    Optional<JpaGameEntity> findActiveGameByPlayer(@Param("status")GameStatus status1,@Param("playerId") UUID playerId);
}
