package coach.hochsauerland.kata;

import org.slf4j.Logger;

import java.util.Arrays;

import static org.slf4j.LoggerFactory.getLogger;

/**
 * The board is just a copy for the client, where access to the data is not possible.
 */
public class PlayerBoard {

    private static final Logger logger = getLogger(PlayerBoard.class);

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

    public BoardDimension getBoardDimension() {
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

    public void validate(final Type[][] result) {
        boolean error = false;
        for(int row = 0; row < cells.length; row++) {
            for(int col = 0; col < cells[0].length; col++) {
                if(result[row][col] == cells[row][col]) {
                    logger.info("OK row {}, col {}", row, col);
                }
                if(result[row][col] != cells[row][col]) {
                    error = true;
                    logger.error("row {}, col {} is {} / {}", row, col, result[row][col], cells[row][col]);
                }
            }
        }

        if(error) {
            throw new MineExplodedException();
        }

    }

    public Position[] neighboursInBoardRange(final Position position) {
        final BoardDimension boardDimension = getBoardDimension();

        return Arrays.stream(position.possibleNeighbours())
                .filter(this::isInBoardRangeMin)
                .filter(neighbour -> isInBoardRangeMax(neighbour, boardDimension))
                .filter(neighbour -> !isLandscape(neighbour))
                .toArray(Position[]::new);

    }


    private boolean isInBoardRangeMax(final Position neighbour, final BoardDimension boardDimensions) {
        return neighbour.row() < boardDimensions.rows() && neighbour.col() < boardDimensions.columns();
    }

    private boolean isInBoardRangeMin(final Position neighbour) {
        return neighbour.row() >= 0 && neighbour.col() >= 0;
    }

}
