package be.kdg.reversibackend.domain;
import org.jmolecules.ddd.annotation.*;
import org.springframework.util.Assert;

import java.util.UUID;

@ValueObject
public record PlayerId(UUID id) {
    public PlayerId {
        Assert.notNull(id, "PlayerId must not be null");
    }
}
