package be.kdg.reversibackend.api.dto;

import be.kdg.reversibackend.domain.Cell;
import be.kdg.reversibackend.domain.board.ReversiBoard;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public record ReversiBoardDto(CellDto[][] cells, int[][] directions) {
    public static ReversiBoardDto fromDomain(ReversiBoard board) {
        CellDto[][] dtoCells = new CellDto[ReversiBoard.BOARD_SIZE][ReversiBoard.BOARD_SIZE];

        for (int r = 0; r < ReversiBoard.BOARD_SIZE; r++) {
            for (int c = 0; c < ReversiBoard.BOARD_SIZE; c++) {
                Cell cell = board.getCells()[r][c];
                dtoCells[r][c] = new CellDto(cell.getRow(), cell.getColumn(), cell.getDisc().toString());
            }
        }

        return new ReversiBoardDto(dtoCells, board.getDirections());
    }

}
