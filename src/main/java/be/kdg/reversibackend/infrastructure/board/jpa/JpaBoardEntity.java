package be.kdg.reversibackend.infrastructure.board.jpa;

//import be.kdg.reversibackend.domain.Cell;
import be.kdg.reversibackend.domain.Disc;
import be.kdg.reversibackend.domain.board.ReversiBoard;
import be.kdg.reversibackend.domain.board.ReversiBoardId;
import be.kdg.reversibackend.infrastructure.converters.CellArrayConverter;
import be.kdg.reversibackend.infrastructure.converters.IntArray2DConverter;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "reversi_boards")
public class JpaBoardEntity {
    @Id
    private UUID id;

    @Convert(converter = CellArrayConverter.class)
    @Column(columnDefinition = "TEXT")
//    private Cell[][] cells;
    private Disc[][] cells;

    @Convert(converter = IntArray2DConverter.class)
    @Column(columnDefinition = "TEXT")
    private int[][] directions;

    public JpaBoardEntity() {} // Jpa default constructor

    public JpaBoardEntity(UUID id, Disc[][] cells, int[][] directions) {
        this.id = id;
        this.cells = cells;
        this.directions = directions;
    }

    public static JpaBoardEntity fromDomain(ReversiBoard board) {
        return new JpaBoardEntity(
                board.getReversiBoardId().id(),
                board.getCells(),
                board.getDirections()
        );
    }

    public ReversiBoard toDomain() {
        return new ReversiBoard(
                new ReversiBoardId(id),
                cells,
                directions
        );
    }
}

