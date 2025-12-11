package coach.hochsauerland.kata;


import java.util.Random;
import java.util.function.Consumer;

class RandomMineConsumer implements Consumer<BoardFactory> {
    private final int mineCount;
    private final Random random = new Random();

    RandomMineConsumer(int mineCount) {
        this.mineCount = mineCount;
    }

    @Override
    public void accept(BoardFactory board) {

        int placed = 0;
        while (placed < mineCount) {
            int row = random.nextInt(5);
            int col = random.nextInt(5);

            final var position = new Position(row, col);

            if(!board.isSafeSeaCell(position)) {
                board.placeMine(position);
                placed++;
            }

        }
    }
}

