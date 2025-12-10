package be.kdg.reversibackend.infrastructure.jpa;

import be.kdg.reversibackend.domain.Cell;
import be.kdg.reversibackend.domain.ReversiBoard;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import org.jmolecules.ddd.annotation.Entity;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "reversi_boards")
@AllArgsConstructor
public class JpaReversiBoardEntity {
    private JpaCellEntity[][] cells;
    private int[][] directions;

    public static JpaReversiBoardEntity fromDomain(ReversiBoard reversiBoard) {
        // Convert Cell[][] to JpaCellEntity[][]
        Cell[][] domainCells = reversiBoard.getCells();

        JpaCellEntity[][] jpaCells = new JpaCellEntity[ReversiBoard.BOARD_SIZE][ReversiBoard.BOARD_SIZE];

        for (int r = 0; r < domainCells.length; r++) {
            for (int c = 0; c < domainCells[r].length; c++) {
                jpaCells[r][c] = JpaCellEntity.fromDomain(domainCells[r][c]);
            }
        }

        return new JpaReversiBoardEntity(jpaCells, reversiBoard.getDirections());
    }

    public ReversiBoard toDomain() {
        // convert each JPA cell to domain cell
        Cell[][] domainCells = new Cell[ReversiBoard.BOARD_SIZE][ReversiBoard.BOARD_SIZE];

        for (int r = 0; r < cells.length; r++) {
            for (int c = 0; c < cells[r].length; c++) {
                domainCells[r][c] = cells[r][c].toDomain();
            }
        }

        return new ReversiBoard(domainCells, directions);
    }

}

