package be.kdg.reversibackend.api.dto.player;

import be.kdg.reversibackend.api.dto.game.GameDto;
import be.kdg.reversibackend.api.dto.game.ReversiBoardDto;
import be.kdg.reversibackend.domain.game.Game;
import be.kdg.reversibackend.domain.player.Player;
import org.jmolecules.ddd.annotation.ValueObject;

import java.util.UUID;

@ValueObject
public record PlayerDto(UUID playerId, String userName, String disc) {
    public static PlayerDto fromDomain(final Player player) {
        return new PlayerDto(
                player.getPlayerId().id(),
                player.getPlayerName(),
                player.getDisc().toString()
        );
    }
}
