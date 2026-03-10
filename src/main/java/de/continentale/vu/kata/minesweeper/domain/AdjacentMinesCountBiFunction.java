package de.continentale.vu.kata.minesweeper.domain;

import java.util.Arrays;
import java.util.function.BiFunction;

class AdjacentMinesCountBiFunction implements BiFunction<PlayerBoard, Position, Integer> {

    @Override
    public Integer apply(final PlayerBoard playerBoard, final Position position) {

        final var boardDimensions = playerBoard.getBoardDimension();

        return (int) Arrays.stream(position.possibleNeighbours())
                .filter(this::isInBoardRangeMin)
                .filter(neighbour -> isInBoardRangeMax(neighbour, boardDimensions))
                .filter(playerBoard::isMine)
                .count();
    }

    private boolean isInBoardRangeMax(final Position neighbour, final BoardDimension boardDimensions) {
        return neighbour.row() < boardDimensions.rows() && neighbour.col() < boardDimensions.columns();
    }

    private boolean isInBoardRangeMin(final Position neighbour) {
        return neighbour.row() >= 0 && neighbour.col() >= 0;
    }
}
