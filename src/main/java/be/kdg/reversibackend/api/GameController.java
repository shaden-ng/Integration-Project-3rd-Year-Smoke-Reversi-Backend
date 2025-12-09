package be.kdg.reversibackend.api;

import be.kdg.reversibackend.application.GameService;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GameController {
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }
}
