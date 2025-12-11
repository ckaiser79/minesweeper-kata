package coach.hochsauerland.kata;

/**
 * The board is just a copy for the client, where access to the data is not possible.
 */
public class PlayerBoard {

    private final Type[][] cells;
    private boolean gameIsRunning;

    public PlayerBoard(final Type[][] cells) {
        this.cells = cells;
        gameIsRunning = true;
    }

    public Cell openCell(final int row, final int col) throws IllegalArgumentException, MineExplodedException {

        assertGameIsRunning();

        final var type = cells[row][col];

        if(type == Type.MINE) {
            gameIsRunning = false;
            throw new MineExplodedException();
        }

        return type == Type.LANDSCAPE ? LandscapeCell.INSTANCE : new SeaCell(0);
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
