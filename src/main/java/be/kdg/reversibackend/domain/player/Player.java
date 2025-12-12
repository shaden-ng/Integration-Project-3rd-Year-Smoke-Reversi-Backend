package be.kdg.reversibackend.domain.player;

import be.kdg.reversibackend.domain.Disc;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;
import org.jmolecules.ddd.annotation.ValueObject;

import java.util.UUID;

@Entity
@Getter
@AllArgsConstructor
public class Player {
    private PlayerId playerId;
    private String playerName;
    private Disc disc;
}
