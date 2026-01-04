package be.kdg.reversibackend.api.dto.player;

import be.kdg.reversibackend.domain.player.Player;
import org.jmolecules.ddd.annotation.ValueObject;

import java.util.UUID;

@ValueObject
public record PlayerDto(UUID playerId, String userName, String disc, boolean isAi) {
    public static PlayerDto fromDomain(final Player player) {
        return new PlayerDto(
                player.getPlayerId().id(),
                player.getPlayerName(),
                player.getDisc().toString(),
                player.isAI()
        );
    }
}
