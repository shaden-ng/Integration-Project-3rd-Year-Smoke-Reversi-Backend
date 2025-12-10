package be.kdg.reversibackend.infrastructure;

import be.kdg.reversibackend.domain.game.GameRepository;
import be.kdg.reversibackend.infrastructure.jpa.JpaGameRepository;
import org.springframework.stereotype.Repository;

@Repository
public class DbGameRepository implements GameRepository {
    private final JpaGameRepository jpaGameRepository;

    public DbGameRepository(JpaGameRepository jpaGameRepository) {
        this.jpaGameRepository = jpaGameRepository;
    }
}
