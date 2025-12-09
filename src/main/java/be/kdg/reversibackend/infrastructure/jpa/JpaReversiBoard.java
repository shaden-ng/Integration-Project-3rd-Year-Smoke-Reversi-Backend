package be.kdg.reversibackend.infrastructure.jpa;

import jakarta.persistence.Table;
import org.jmolecules.ddd.annotation.Entity;

@Entity
@Table(name = "reversi_boards")
public class JpaReversiBoard {
    private JpaCell[][] cells;
    private int[][] directions;
}
