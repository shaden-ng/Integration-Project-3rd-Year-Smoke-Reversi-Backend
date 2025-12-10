package be.kdg.reversibackend.infrastructure.jpa;

import be.kdg.reversibackend.domain.Cell;
import be.kdg.reversibackend.domain.ReversiBoard;
import be.kdg.reversibackend.domain.ReversiBoardId;
import be.kdg.reversibackend.infrastructure.converters.CellArrayConverter;
import be.kdg.reversibackend.infrastructure.converters.IntArray2DConverter;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "reversi_boards")
public class JpaReversiBoardEntity {
    @Id
    private UUID id;

    @Convert(converter = CellArrayConverter.class)
    @Column(columnDefinition = "TEXT")
    private Cell[][] cells;

    @Convert(converter = IntArray2DConverter.class)
    @Column(columnDefinition = "TEXT")
    private int[][] directions;

    public JpaReversiBoardEntity() {} // Jpa default constructor

    public JpaReversiBoardEntity(UUID id, Cell[][] cells, int[][] directions) {
        this.id = id;
        this.cells = cells;
        this.directions = directions;
    }

    public static JpaReversiBoardEntity fromDomain(ReversiBoard board) {
        return new JpaReversiBoardEntity(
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

