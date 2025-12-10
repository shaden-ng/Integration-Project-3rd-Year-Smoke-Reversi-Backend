package be.kdg.reversibackend.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;

@Entity
@Getter
@AllArgsConstructor
public class ReversiBoard {
    public static int BOARD_SIZE = 8;
    private Cell[][] cells;
    private int[][] directions;

    public ReversiBoard() { // for creating a new game
        Cell[][] cells = new Cell[BOARD_SIZE][BOARD_SIZE];
//        int[][] directions = new int[][];
    }
}
