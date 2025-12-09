package be.kdg.reversibackend.api.dto;

import be.kdg.reversibackend.domain.Game;
import be.kdg.reversibackend.domain.PlayerId;
import be.kdg.reversibackend.domain.ReversiBoard;
import org.jmolecules.ddd.annotation.ValueObject;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.UUID;

@ValueObject
public record GameDto(UUID gameId, UUID lobbyId, ReversiBoardDto boardDto, UUID blackPlayer, UUID whitePlayer, String currentTurn, String gameStatus, int consecutivePasses, LocalDateTime startTime, LocalDateTime endTime) {
    public static GameDto fromDomain(Game game) {
        return new GameDto(game.getGameId().id(), game.getLobbyId(), game.getBoard(), game.getBlackPlayer().id(), game.getWhitePlayer().id(), game.getCurrentTurn(), game.getGameStatus(), game.getConsecutivePasses(), game.getStartTime(), game.getEndTime());
    }
}
