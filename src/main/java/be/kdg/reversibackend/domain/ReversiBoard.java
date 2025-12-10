package be.kdg.reversibackend.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;

@Entity
@Getter
@AllArgsConstructor
public class ReversiBoard {
    public static int BOARD_SIZE = 8;
    private ReversiBoardId reversiBoardId;
    private Cell[][] cells;
    private int[][] directions;

    public ReversiBoard() { // for creating a new game
        this.cells = new Cell[BOARD_SIZE][BOARD_SIZE];
        for (int r = 0; r < BOARD_SIZE; r++) {
            for (int c = 0; c < BOARD_SIZE; c++) {
                this.cells[r][c] = new Cell(r, c, Disc.EMPTY);
            }
        }
//        this.directions = new int[][]; TODO?
    }
}
