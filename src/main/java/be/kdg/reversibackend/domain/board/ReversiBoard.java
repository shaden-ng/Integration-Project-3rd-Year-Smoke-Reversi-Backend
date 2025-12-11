package be.kdg.reversibackend.domain.board;

import be.kdg.reversibackend.domain.Cell;
import be.kdg.reversibackend.domain.Disc;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;

import java.util.UUID;

@Entity
@Getter
@AllArgsConstructor
public class ReversiBoard {
    public static int BOARD_SIZE = 8;
    private ReversiBoardId reversiBoardId;
    private Cell[][] cells;
    private int[][] directions;

    public ReversiBoard() { // for creating a new game
        this.reversiBoardId = new ReversiBoardId(UUID.randomUUID());
        this.cells = new Cell[BOARD_SIZE][BOARD_SIZE];
        for (int r = 0; r < BOARD_SIZE; r++) {
            for (int c = 0; c < BOARD_SIZE; c++) {
                this.cells[r][c] = new Cell(r, c, Disc.EMPTY);
            }
        }
        boolean swap = Math.random() < 0.5;
        Disc color1 = swap ? Disc.BLACK : Disc.WHITE;
        Disc color2 = swap ? Disc.WHITE : Disc.BLACK;

        // Initial Reversi setup
        int mid = BOARD_SIZE / 2;

        this.cells[mid - 1][mid - 1].placeDisc(color1);
        this.cells[mid][mid].placeDisc(color1);

        this.cells[mid - 1][mid].placeDisc(color2);
        this.cells[mid][mid - 1].placeDisc(color2);

        // Initialize directions array
        this.directions = new int[][] {
                {-1, -1}, {-1, 0}, {-1, 1},
                {0, -1},           {0, 1},
                {1, -1},  {1, 0},  {1, 1}
        };
    }
}
