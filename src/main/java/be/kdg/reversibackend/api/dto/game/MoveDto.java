package be.kdg.reversibackend.api.dto.game;

import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public record MoveDto(String id, int row, int column) {
}
