package be.kdg.reversibackend.api.dto;

import be.kdg.reversibackend.domain.game.Game;
import org.jmolecules.ddd.annotation.ValueObject;

import java.time.LocalDateTime;
import java.util.UUID;

@ValueObject
public record GameDto(UUID gameId, UUID lobbyId, ReversiBoardDto boardDto, UUID blackPlayer, UUID whitePlayer, String currentTurn, String gameStatus, int consecutivePasses, LocalDateTime startTime, LocalDateTime endTime) {
    public static GameDto fromDomain(final Game game) {
        return new GameDto(
                game.getGameId().id(),
                game.getLobbyId(),
                ReversiBoardDto.fromDomain(game.getBoard()),
                game.getBlackPlayer().id(),
                game.getWhitePlayer().id(),
                game.getCurrentTurn().toString(),
                game.getGameStatus().toString(),
                game.getConsecutivePasses(),
                game.getStartTime(),
                game.getEndTime()
        );
    }
}
