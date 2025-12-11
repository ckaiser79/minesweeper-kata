package coach.hochsauerland.kata;


import java.util.Arrays;

class BoardFactory {

    private final int rows;
    private final int cols;
    private final Type[][] cells;

    BoardFactory(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.cells = new Type[rows][cols];
        initBoard();
    }

    private void initBoard() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cells[r][c] = Type.SAFE;
            }
        }
    }

    void placeMine(int row, int col) {
        cells[row][col] = Type.MINE;
    }

    void placeLandscape(int row, int col) {
        cells[row][col] = Type.LANDSCAPE;
    }

    PlayerBoard createPlayerBoard() {

        final var copy = new Type[rows][cols];

        for (int r = 0; r < rows; r++) {
            System.arraycopy(this.cells[r], 0, copy[r], 0, cols);
        }

        return new PlayerBoard(copy);
    }

    @Override
    public String toString() {
        return Arrays.deepToString(cells);
    }

    public boolean isSafeSeaCell(final int row, final int col) {
        return cells[row][col] == Type.SAFE;
    }

    /**
     * not public
     */
    public Type[][] getCells() {
        return cells;
    }
}