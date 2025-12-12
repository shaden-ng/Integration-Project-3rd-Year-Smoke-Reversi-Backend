package be.kdg.reversibackend.domain.board;

import be.kdg.reversibackend.domain.Cell;
import be.kdg.reversibackend.domain.Disc;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;

import java.util.*;

@Entity
@Getter
@AllArgsConstructor
public class ReversiBoard {
    public static int BOARD_SIZE = 8;
    private ReversiBoardId reversiBoardId;
    private Cell[][] cells;
    private int[][] directions;


    public Map<Disc, Integer> countDiscs() {
        Map<Disc, Integer> counts = new HashMap<>();
        counts.put(Disc.BLACK, 0);
        counts.put(Disc.WHITE, 0);

        for (int row = 0; row < cells.length; row++) {
            for (int col = 0; col < cells[row].length; col++) {
                Disc disc = cells[row][col].getDisc();
                if (disc == Disc.BLACK) {
                    counts.put(Disc.BLACK, counts.get(Disc.BLACK) + 1);
                } else if (disc == Disc.WHITE) {
                    counts.put(Disc.WHITE, counts.get(Disc.WHITE) + 1);
                }
            }
        }

        return counts;
    }

    public ReversiBoard() {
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

        int mid = BOARD_SIZE / 2;

        this.cells[mid - 1][mid - 1].placeDisc(color1);
        this.cells[mid][mid].placeDisc(color1);

        this.cells[mid - 1][mid].placeDisc(color2);
        this.cells[mid][mid - 1].placeDisc(color2);

        this.directions = new int[][] {
                {-1, -1}, {-1, 0}, {-1, 1},
                {0, -1},           {0, 1},
                {1, -1},  {1, 0},  {1, 1}
        };
    }
}