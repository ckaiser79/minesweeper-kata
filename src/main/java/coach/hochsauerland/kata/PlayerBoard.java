package coach.hochsauerland.kata;

/**
 * The board is just a copy for the client, where access to the data is not possible.
 */
public class PlayerBoard {

    private final Type[][] cells;
    private boolean gameIsRunning;

    private final AdjacentMinesCountBiFunction adjacentMinesCountBiFunction = new AdjacentMinesCountBiFunction();

    public PlayerBoard(final Type[][] cells) {
        this.cells = cells;
        gameIsRunning = true;
    }

    public Cell openCell(final Position position) throws IllegalArgumentException, MineExplodedException {

        assertGameIsRunning();

        final var type = cells[position.row()][position.col()];

        if(type == Type.MINE) {
            gameIsRunning = false;
            throw new MineExplodedException();
        }

        return createCellBasedOneType(type, position);
    }

    public Cell openCell(final int row, final int col) throws IllegalArgumentException, MineExplodedException {

        final Position position = new Position(row, col);
        return openCell(position);
    }

    private Cell createCellBasedOneType(final Type type, final Position position) {
        if (type == Type.LANDSCAPE) {
            return LandscapeCell.INSTANCE;
        } else {
            final var count = adjacentMinesCountBiFunction
                    .apply(this, position);
            return new SeaCell(count);
        }
    }

    private void assertGameIsRunning() {
        if(!gameIsRunning) {
            throw new GameNotRunningException();
        }
    }

    public BoardDimension getBoardDimensions() {
        return new BoardDimension(cells.length, cells[0].length);
    }

    public boolean isLandscape(final Position position) {
        return cells[position.row()][position.col()] == Type.LANDSCAPE;
    }

    @Override
    public String toString() {
        return BoardDebuggingUtils.asString(cells);
    }

    public boolean isMine(final Position position) {
        return cells[position.row()][position.col()] == Type.MINE;
    }
}
