package de.continentale.vu.kata.minesweeper.domain;


import java.util.Random;
import java.util.function.Consumer;

class RandomMineConsumer implements Consumer<BoardFactory> {
    private final int mineCount;
    private final Random random;

    RandomMineConsumer(int mineCount, final Random random) {
        this.mineCount = mineCount;
        this.random = random;
    }

    RandomMineConsumer(int mineCount) {
        this(mineCount, new Random());
    }

    @Override
    public void accept(BoardFactory board) {

        final var boardDimension = board.getBoardDimensions();

        int placed = 0;
        while (placed < mineCount) {
            int row = random.nextInt(boardDimension.rows());
            int col = random.nextInt(boardDimension.columns());

            final var position = new Position(row, col);

            if(board.isSafeSeaCell(position)) {
                board.placeMine(position);
                placed++;
            }

        }
    }
}

