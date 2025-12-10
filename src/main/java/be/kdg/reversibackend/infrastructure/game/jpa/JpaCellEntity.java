//package be.kdg.reversibackend.infrastructure.jpa;
//
//import be.kdg.reversibackend.domain.Cell;
//import be.kdg.reversibackend.domain.Disc;
//import jakarta.persistence.EnumType;
//import jakarta.persistence.Enumerated;
//import jakarta.persistence.Table;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import org.jmolecules.ddd.annotation.ValueObject;
//
//@ValueObject
//@Table(name = "cells")
//@AllArgsConstructor
//@Getter
//public class JpaCellEntity {
//    private int row;
//    private int column;
//    @Enumerated(EnumType.STRING)
//    private Disc disc;
//
//    public static JpaCellEntity fromDomain(Cell cell) {
//        return new JpaCellEntity(cell.getRow(), cell.getColumn(), cell.getDisc());
//    }
//
//    public Cell toDomain() {
//        return new Cell(row, column, disc);
//    }
//}
