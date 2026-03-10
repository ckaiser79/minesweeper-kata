package de.continentale.vu.kata.minesweeper.domain;

public class Game {

    public PlayerBoard newGame(int mines, int rows, int cols, int islandSize) {

        final BoardFactory boardFactory = new BoardFactory(rows, cols);

        new SimpleIslandGenerationConsumer(islandSize)
                .andThen(new RandomMineConsumer(mines))
                .accept(boardFactory);

        return boardFactory.createPlayerBoard();

    }
}
