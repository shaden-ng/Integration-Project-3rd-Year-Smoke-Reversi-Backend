package be.kdg.reversibackend.domain.game;

import org.jmolecules.ddd.annotation.ValueObject;
import org.springframework.util.Assert;

import java.util.UUID;

@ValueObject
public record GameId(UUID id) {
    public GameId {
        Assert.notNull(id, "GameId must not be null");
    }
}
