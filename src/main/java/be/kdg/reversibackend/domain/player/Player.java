package be.kdg.reversibackend.domain.player;

import be.kdg.reversibackend.domain.Disc;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
@Getter
@AllArgsConstructor
public class Player {
    private PlayerId playerId;
    private String playerName;
    private Disc disc;
}
