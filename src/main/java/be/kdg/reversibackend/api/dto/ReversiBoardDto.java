package be.kdg.reversibackend.api.dto;

//import be.kdg.reversibackend.domain.Cell;
import be.kdg.reversibackend.domain.board.ReversiBoard;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public record ReversiBoardDto(String[][] cells, int[][] directions) {
    public static ReversiBoardDto fromDomain(ReversiBoard board) {
        String[][] dtoCells = new String[ReversiBoard.BOARD_SIZE][ReversiBoard.BOARD_SIZE];

        for (int r = 0; r < ReversiBoard.BOARD_SIZE; r++) {
            for (int c = 0; c < ReversiBoard.BOARD_SIZE; c++) {
                dtoCells[r][c] = board.getCells()[r][c].name(); // Convert Disc enum to string
            }
        }

        return new ReversiBoardDto(dtoCells, board.getDirections());
    }

}
