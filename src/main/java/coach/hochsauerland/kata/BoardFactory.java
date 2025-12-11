package coach.hochsauerland.kata;


import org.slf4j.Logger;

import java.util.Arrays;

import static org.slf4j.LoggerFactory.getLogger;

class BoardFactory {

    private static final Logger logger = getLogger(BoardFactory.class);

    private final int rows;
    private final int columns;
    private final Type[][] cells;

    BoardFactory(int rows, int cols) {
        this.rows = rows;
        this.columns = cols;
        this.cells = new Type[rows][cols];
        initBoard();
    }

    private void initBoard() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                cells[r][c] = Type.SAFE;
            }
        }
    }

    void placeMine(final Position position) {
        cells[position.row()][position.col()] = Type.MINE;
    }

    void placeLandscape(final Position position) {
        cells[position.row()][position.col()] = Type.LANDSCAPE;
    }

    PlayerBoard createPlayerBoard() {

        final var copy = new Type[rows][columns];

        for (int r = 0; r < rows; r++) {
            System.arraycopy(this.cells[r], 0, copy[r], 0, columns);
        }

        final PlayerBoard playerBoard = new PlayerBoard(copy);
        if(logger.isTraceEnabled()) {
            logger.trace("<< createPlayerBoard() : \n{}", playerBoard);
        }

        return playerBoard;
    }

    @Override
    public String toString() {
        return Arrays.deepToString(cells);
    }

    @Deprecated
    public boolean isSafeSeaCell(final int row, final int col) {
        return cells[row][col] == Type.SAFE;
    }

    public boolean isSafeSeaCell(final Position pos) {
        return cells[pos.row()][pos.col()] == Type.SAFE;
    }

    /**
     * not public
     */
    public Type[][] getCells() {
        return cells;
    }

    public BoardDimension getBoardDimensions() {
        return new BoardDimension(rows, columns);
    }
}