package be.kdg.reversibackend.application;

import be.kdg.reversibackend.domain.game.GameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class GameService {
    private final GameRepository dbGameRepository;

    public GameService(GameRepository dbGameRepository) {
        this.dbGameRepository = dbGameRepository;
    }
}
