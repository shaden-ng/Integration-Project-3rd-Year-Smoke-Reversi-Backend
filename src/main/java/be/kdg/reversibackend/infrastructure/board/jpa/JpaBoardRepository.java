package be.kdg.reversibackend.infrastructure.board.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface JpaBoardRepository extends JpaRepository<JpaBoardEntity, UUID> {
}
