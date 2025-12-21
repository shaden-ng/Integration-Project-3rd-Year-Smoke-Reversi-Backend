package be.kdg.reversibackend.api.dto.game;

import org.jmolecules.ddd.annotation.ValueObject;
import org.springframework.util.Assert;

import java.util.UUID;

@ValueObject
public record NewAIGameDto(UUID playerId) {
    public NewAIGameDto {
        Assert.notNull(playerId, "playerId must not be null");
    }
}
