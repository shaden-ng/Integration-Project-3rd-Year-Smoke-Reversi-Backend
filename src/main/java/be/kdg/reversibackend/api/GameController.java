package be.kdg.reversibackend.api;

import be.kdg.reversibackend.api.dto.GameDto;
import be.kdg.reversibackend.api.dto.NewGameDto;
import be.kdg.reversibackend.application.GameService;
import be.kdg.reversibackend.domain.game.Game;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/games")
public class GameController {
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping
    public ResponseEntity<GameDto> AddGame(@RequestBody NewGameDto dto) {
//        PlayerId player1Id = new PlayerId(dto.player1Id());
//        PlayerId player2Id = new PlayerId(dto.player2Id());

        final Game game = gameService.addGame(dto.player1Id(), dto.player2Id());

        return ResponseEntity.ok(GameDto.fromDomain(game));
    }
}
