package be.kdg.reversibackend.api;

import be.kdg.reversibackend.api.dto.game.GameDto;
import be.kdg.reversibackend.api.dto.game.MoveDto;
import be.kdg.reversibackend.api.dto.game.NewGameDto;
import be.kdg.reversibackend.application.GameService;
import be.kdg.reversibackend.domain.game.Game;
import be.kdg.reversibackend.domain.game.GameId;
import be.kdg.reversibackend.domain.player.PlayerId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/games")
public class GameController {
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping
    public ResponseEntity<GameDto> addGame(@RequestBody NewGameDto dto) {
//        PlayerId player1Id = new PlayerId(dto.player1Id());
//        PlayerId player2Id = new PlayerId(dto.player2Id());

        final Game game = gameService.addGame(dto.player1Id(), dto.player2Id());

        return ResponseEntity.status(HttpStatus.CREATED).body(GameDto.fromDomain(game));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GameDto> getGame(@PathVariable UUID id) {
        return ResponseEntity.ok(
                GameDto.fromDomain(
                        gameService.getGame(new GameId(id))
                )
        );
    }

//    @PostMapping("/{id}/moves")
//    public ResponseEntity<GameDto> makeMove(@RequestBody MoveDto dto) {
//        PlayerId player1Id = new PlayerId(UUID.fromString(dto.id()));
////        PlayerId player2Id = new PlayerId(dto.player2Id());
//
//        final Game game = gameService.makeMove(player1Id, dto.row(), dto.column());
//
//        return ResponseEntity.ok(GameDto.fromDomain(game));
//    }
}
