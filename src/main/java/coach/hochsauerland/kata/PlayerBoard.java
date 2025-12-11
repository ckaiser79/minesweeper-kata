package coach.hochsauerland.kata;

public class PlayerBoard {
    private final Type[][] cells;

    PlayerBoard(final Type[][] cells) {
        this.cells = cells;
    }

    Cell openCell(final int row, final int col) throws IllegalArgumentException, MineExplodedException {

        final var type = cells[row][col];

        if(type == Type.MINE) {
            throw new MineExplodedException();
        }

        return type == Type.LANDSCAPE ? LandscapeCell.INSTANCE : new SeaCell(0);
    }
}
