package be.kdg.reversibackend.domain.board;

import org.jmolecules.ddd.annotation.ValueObject;
import org.springframework.util.Assert;

import java.util.UUID;

@ValueObject
public record ReversiBoardId(UUID id) {
    public ReversiBoardId {
        Assert.notNull(id, "ReversiBoardId must not be null");
    }
}
