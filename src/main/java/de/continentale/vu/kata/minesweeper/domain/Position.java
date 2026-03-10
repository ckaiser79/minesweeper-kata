package de.continentale.vu.kata.minesweeper.domain;

public record Position(int row, int col) {

    /**
     * @return negative index as well or index which are out of bounds
     */
    public Position[] possibleNeighbours() {

        return new Position[]{
                new Position(row - 1, col - 1), // oben links
                new Position(row - 1, col),     // oben
                new Position(row - 1, col + 1), // oben rechts

                new Position(row, col - 1),     // links
                new Position(row, col + 1),     // rechts

                new Position(row + 1, col - 1), // unten links
                new Position(row + 1, col),     // unten
                new Position(row + 1, col + 1)  // unten rechts

        };
    }
}
