package be.kdg.reversibackend.api.dto.game;

import be.kdg.reversibackend.api.dto.player.PlayerDto;
import be.kdg.reversibackend.domain.game.Game;
import org.jmolecules.ddd.annotation.ValueObject;

import java.time.LocalDateTime;
import java.util.UUID;

@ValueObject
public record GameDto(UUID gameId, UUID lobbyId, ReversiBoardDto boardDto, PlayerDto blackPlayer, PlayerDto whitePlayer, String currentTurn, String gameStatus, int consecutivePasses, LocalDateTime startTime, LocalDateTime endTime) {
    public static GameDto fromDomain(final Game game) {
        return new GameDto(
                game.getGameId().id(),
                game.getLobbyId(),
                ReversiBoardDto.fromDomain(game.getBoard()),
                PlayerDto.fromDomain(game.getBlackPlayer()),
                PlayerDto.fromDomain(game.getWhitePlayer()),
                game.getCurrentTurn().toString(),
                game.getGameStatus().toString(),
                game.getConsecutivePasses(),
                game.getStartTime(),
                game.getEndTime()
        );
    }
}
