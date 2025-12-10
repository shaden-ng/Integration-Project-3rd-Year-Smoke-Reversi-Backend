package be.kdg.reversibackend.infrastructure.game.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface JpaGameRepository extends JpaRepository<JpaGameEntity, UUID> {
}
