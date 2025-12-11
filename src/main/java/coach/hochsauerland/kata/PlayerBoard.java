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
}
