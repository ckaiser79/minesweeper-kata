package coach.hochsauerland.kata;

public class PlayerBoard {
    private final Type[][] cells;

    PlayerBoard(final Type[][] cells) {
        this.cells = cells;
    }
    int openCell(final int row, final int col) throws IllegalArgumentException, MineExplodedException {
        throw new UnsupportedOperationException();
    }
}
