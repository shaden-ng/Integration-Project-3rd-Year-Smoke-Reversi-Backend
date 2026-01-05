package be.kdg.reversibackend.api;

import be.kdg.reversibackend.api.dto.game.GameDto;
import be.kdg.reversibackend.api.dto.game.MoveDto;
import be.kdg.reversibackend.api.dto.game.NewAIGameDto;
import be.kdg.reversibackend.application.GameService;
import be.kdg.reversibackend.domain.Disc;
import be.kdg.reversibackend.domain.game.Game;
import be.kdg.reversibackend.domain.game.GameId;
import be.kdg.reversibackend.domain.player.PlayerId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/games")
public class GameController {
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    // stand alone game only !!! ( = NOT FROM GAME PLATFORM) [deprecated]
    @PostMapping
    public ResponseEntity<GameDto> createNewGame() {
        final Game game = gameService.addGame();
        return ResponseEntity.status(HttpStatus.CREATED).body(GameDto.fromDomain(game));
    }

    // stand alone game only !!! ( = NOT FROM GAME PLATFORM) [deprecated]
    @PostMapping("/ai")
    public ResponseEntity<GameDto> createNewGameAgainstAi(@RequestBody NewAIGameDto dto) {
        final Game game = gameService.addGameAgainstAi(dto.playerId());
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

    @PostMapping("/{id}/moves")
    public ResponseEntity<GameDto> makeMove(@PathVariable UUID id, @RequestBody MoveDto dto) {
        PlayerId playerId = new PlayerId(UUID.fromString(dto.id()));
        GameId gameId = new GameId(id);
        final Game game = gameService.makeMove(gameId, playerId, dto.row(), dto.column());
        return ResponseEntity.ok(GameDto.fromDomain(game));
    }

    @PostMapping("/{id}/ai-moves")
    public ResponseEntity<GameDto> makeAiMove(@PathVariable UUID id) {
        final Game game = gameService.makeAiMove(id);
        return ResponseEntity.ok(GameDto.fromDomain(game));
    }

    // forfeit endpoint - player surrenders
    @PostMapping("/{id}/forfeit")
    public ResponseEntity<GameDto> forfeitGame(
            @PathVariable UUID id,
            @RequestParam UUID playerId) {
        GameId gameId = new GameId(id);
        PlayerId playerIdObj = new PlayerId(playerId);
        final Game game = gameService.forfeitGame(gameId, playerIdObj);
        return ResponseEntity.ok(GameDto.fromDomain(game));
    }

    // force end game - ends immediately
    @PostMapping("/{id}/end")
    public ResponseEntity<GameDto> endGame(@PathVariable UUID id) {
        GameId gameId = new GameId(id);
        final Game game = gameService.endGame(gameId);
        return ResponseEntity.ok(GameDto.fromDomain(game));
    }

    @GetMapping("/{id}/{disc}/moves")
    public ResponseEntity<List<int[]>> getValidMoves(@PathVariable UUID id, @PathVariable Disc disc) {
        GameId gameId = new GameId(id);
        final Game game = gameService.getGame(gameId);
        List<int[]> validMoves = game.getBoard().getValidMoves(disc);
        return ResponseEntity.ok(validMoves);
    }
}
