package be.kdg.reversibackend.domain.board;

import be.kdg.reversibackend.domain.Disc;
import be.kdg.reversibackend.domain.exceptions.InvalidMoveException;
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
    private Disc[][] cells;
    private int[][] directions;


    public Map<Disc, Integer> countDiscs() {
        Map<Disc, Integer> counts = new HashMap<>();
        counts.put(Disc.BLACK, 0);
        counts.put(Disc.WHITE, 0);
        counts.put(Disc.EMPTY, 0);

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                Disc disc = cells[row][col];
                counts.put(disc, counts.get(disc) + 1);
            }
        }

        return counts;
    }


    public ReversiBoard() {
        this.reversiBoardId = new ReversiBoardId(UUID.randomUUID());
        this.cells = new Disc[BOARD_SIZE][BOARD_SIZE];
        for (int r = 0; r < BOARD_SIZE; r++) {
            for (int c = 0; c < BOARD_SIZE; c++) {
                this.cells[r][c] = Disc.EMPTY;
            }
        }
        boolean swap = Math.random() < 0.5;
        Disc color1 = swap ? Disc.BLACK : Disc.WHITE;
        Disc color2 = swap ? Disc.WHITE : Disc.BLACK;

        // Initial Reversi setup
        int mid = BOARD_SIZE / 2;

        this.cells[mid - 1][mid - 1] = color1;
        this.cells[mid][mid] = color1;

        this.cells[mid - 1][mid] = color2;
        this.cells[mid][mid - 1] = color2;

        // Initialize directions array
        this.directions = new int[][] {
                {-1, -1}, {-1, 0}, {-1, 1},
                {0, -1},           {0, 1},
                {1, -1},  {1, 0},  {1, 1}
        };
    }

    public void placeDiscAndFlip(Disc playerDisc, int row, int column) {
        if (cells[row][column] != Disc.EMPTY) {
            throw new InvalidMoveException("Cell is not empty");
        }

        Disc opponent = playerDisc.opposite();
        boolean validMove = false;

        List<int[]> discsToFlip = new ArrayList<>();

        for (int[] dir : directions) {
            int dr = dir[0];
            int dc = dir[1];

            int r = row + dr;
            int c = column + dc;

            List<int[]> tempFlips = new ArrayList<>();

            // Must start with an adjacent opponent disc
            if (!isOnBoard(r, c) || cells[r][c] != opponent) {
                continue;
            }

            tempFlips.add(new int[]{r, c});
            r += dr;
            c += dc;

            // Continue collecting opponent discs
            while (isOnBoard(r, c) && cells[r][c] == opponent) {
                tempFlips.add(new int[]{r, c});
                r += dr;
                c += dc;
            }

            // Valid only if we close the line with our own disc
            if (isOnBoard(r, c) && cells[r][c] == playerDisc) {
                discsToFlip.addAll(tempFlips);
                validMove = true;
            }
        }

        if (!validMove) {
            throw new InvalidMoveException("No discs will be flipped");
        }

        // Place disc
        cells[row][column] = playerDisc;

        // Flip discs
        for (int[] pos : discsToFlip) {
            cells[pos[0]][pos[1]] = playerDisc;
        }
    }

    // check if cell is still part of the board
    private boolean isOnBoard(int r, int c) {
        return r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE;
    }

    public List<int[]> getValidMoves(Disc disc) {
        List<int[]> validMoves = new ArrayList<>();

        for (int r = 0; r < BOARD_SIZE; r++) {
            for (int c = 0; c < BOARD_SIZE; c++) {
                if (cells[r][c] == Disc.EMPTY && canFlip(disc, r, c)) {
                    validMoves.add(new int[]{r, c});
                }
            }
        }

        return validMoves;
    }

    // Helper method to check if placing a disc flips at least one opponent disc
    private boolean canFlip(Disc playerDisc, int row, int col) {
        Disc opponent = playerDisc.opposite();

        for (int[] dir : directions) {
            int dr = dir[0];
            int dc = dir[1];

            int r = row + dr;
            int c = col + dc;

            // Step 1: Adjacent cell must be opponent
            if (!isOnBoard(r, c) || cells[r][c] != opponent) continue;

            // Step 2: Continue along direction until we hit a player disc or empty
            r += dr;
            c += dc;

            // Continue along direction
            while (isOnBoard(r, c)) {
                if (cells[r][c] == Disc.EMPTY) break;
                if (cells[r][c] == playerDisc) return true; // Valid move
                r += dr;
                c += dc;
            }
        }

        return false; // No flips found
    }

    public boolean hasValidMoves(Disc disc) {
        for (int r = 0; r < BOARD_SIZE; r++) {
            for (int c = 0; c < BOARD_SIZE; c++) {
                if (cells[r][c] == Disc.EMPTY && canFlip(disc, r, c)) {
                    return true; // at least one legal move exists
                }
            }
        }
        return false; // no legal moves
    }

    public boolean isFull() {
        for (int r = 0; r < BOARD_SIZE; r++) {
            for (int c = 0; c < BOARD_SIZE; c++) {
                if (cells[r][c] == Disc.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

}
