package be.kdg.reversibackend.domain;

import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public class Player {
    private PlayerId playerId;
    private String playerName;
    private Disc disc;
}
