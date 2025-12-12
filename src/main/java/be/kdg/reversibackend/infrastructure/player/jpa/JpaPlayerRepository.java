package be.kdg.reversibackend.infrastructure.player.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface JpaPlayerRepository extends JpaRepository<JpaPlayerEntity, UUID> {
}
