package de.continentale.vu.kata.minesweeper.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BoardFactoryTest {

    private final BoardFactory board = new BoardFactory(3,3);

    @Test
    void createPlayerBoard() {

        final var playerBoard = board.createPlayerBoard();
        final Position positionWithMine = new Position(0, 0);
        board.placeMine(positionWithMine);

        SeaCell seaCell = (SeaCell) playerBoard.openCell(positionWithMine);
        assertThat(seaCell.adjacentMines()).isZero();
    }
}