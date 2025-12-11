package coach.hochsauerland.kata;

public class PlayerBoard {
    private final Type[][] cells;
    private boolean gameIsRunning;

    PlayerBoard(final Type[][] cells) {
        this.cells = cells;
        gameIsRunning = true;
    }

    Cell openCell(final int row, final int col) throws IllegalArgumentException, MineExplodedException {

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

    public int getColumns() {
        return cells[0].length;
    }

    public int getRows() {
        return cells.length;
    }

    public boolean isLandscape(final int row, final int col) {
        return cells[row][col] == Type.LANDSCAPE;
    }

    @Override
    public String toString() {
        return BoardDebuggingUtils.asString(cells);
    }
}
