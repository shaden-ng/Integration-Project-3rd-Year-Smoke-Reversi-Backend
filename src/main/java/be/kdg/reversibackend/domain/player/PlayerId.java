package be.kdg.reversibackend.domain.player;

import org.jmolecules.ddd.annotation.ValueObject;
import org.springframework.util.Assert;

import java.util.UUID;

@ValueObject
public record PlayerId(UUID id) {
    public PlayerId {
        Assert.notNull(id, "PlayerId must not be null");
    }
}
