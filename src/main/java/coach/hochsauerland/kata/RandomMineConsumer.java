package coach.hochsauerland.kata;


import java.util.Random;

class RandomMineConsumer {
    private final int mineCount;
    private final Random random = new Random();

    RandomMineConsumer(int mineCount) {
        this.mineCount = mineCount;
    }

    void accept(BoardFactory board) {
        int placed = 0;
        while (placed < mineCount) {
            int row = random.nextInt(5);
            int col = random.nextInt(5);

            if(!board.isSafeSeaCell(row,col)) {
                board.placeMine(row, col);
                placed++;
            }

        }
    }
}

