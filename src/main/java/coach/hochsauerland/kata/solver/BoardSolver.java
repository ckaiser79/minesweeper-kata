package coach.hochsauerland.kata.solver;


import coach.hochsauerland.kata.BoardDimension;
import coach.hochsauerland.kata.Cell;
import coach.hochsauerland.kata.LandscapeCell;
import coach.hochsauerland.kata.MineExplodedException;
import coach.hochsauerland.kata.PlayerBoard;
import coach.hochsauerland.kata.Position;
import org.slf4j.Logger;

import java.util.Random;
import java.util.stream.Stream;

import static org.slf4j.LoggerFactory.getLogger;

/**
 * Klasse löst ein Brett automatisch
 */
public class BoardSolver {

    private static final Logger logger = getLogger(BoardSolver.class);

    private final Random random = new Random();
    private final PlayerBoard playerBoard;

    private final Cell[][] board;

    public BoardSolver(final PlayerBoard playerBoard) {
        this.playerBoard = playerBoard;

        final BoardDimension boardDimension = playerBoard.getBoardDimension();
        board = new Cell[boardDimension.rows()][boardDimension.columns()];

        initBoard(boardDimension);
    }

    private void initBoard(final BoardDimension boardDimension) {

        for (int i = 0; i < boardDimension.rows(); i++) {
            for (int j = 0; j < boardDimension.columns(); j++) {

                final var pos = new Position(i, j);

                if (playerBoard.isLandscape(pos)) {
                    board[i][j] = LandscapeCell.INSTANCE;
                } else {
                    board[i][j] = ClosedSeaCell.INSTANCE;
                }

            }
        }
    }

    // Instead of the table a tree might be better, since it is
    // easier to traverse

    public void solve() throws MineExplodedException {

        final BoardDimension boardDimension = playerBoard.getBoardDimension();

        final CellWithPosition cell = openFirstCell(playerBoard, boardDimension);
        doSolve(cell);
    }

    private void doSolve(final CellWithPosition source) throws MineExplodedException {

        if (!(source.cell() instanceof ClosedSeaCell)) {
            return;
        }

        // open all neighbours
        final Position[] positionsInRange = playerBoard.neighboursInBoardRange(source.position());

        final int adjacentMines = source.cell().adjacentMines();
        logger.debug("source: {}, position: {}, adjacentMines: {}", source.cell().name(), source.position(), adjacentMines);

        if (adjacentMines == 0) {

            final Stream<Position> positions = Stream.of(positionsInRange);
            positions
                    .filter(this::isClosedCell)
                    .forEach(this::openAndSolve);

        } else {

            final long countClosedFields = Stream.of(positionsInRange).filter(this::isClosedCell).count();
            final long countMinedFields = Stream.of(positionsInRange).filter(this::isMinedCell).count();

            logger.debug("countClosedFields: {}, countMinedFields: {}",
                    countClosedFields, countMinedFields);

            Stream.of(positionsInRange).forEach(position -> {

                // all neighbours are mines
                if (countClosedFields + countMinedFields == adjacentMines) {
                    final Position[] neighbours = playerBoard.neighboursInBoardRange(position);
                    Stream.of(neighbours).filter(this::isClosedCell).forEach(this::markMine);
                }

                // all mines are found
                if (countMinedFields == adjacentMines) {
                    final Position[] neighbours = playerBoard.neighboursInBoardRange(position);
                    Stream.of(neighbours).filter(this::isClosedCell).forEach(this::openAndSolve);
                }

            });
        }
    }

    private void openAndSolve(Position position) {
        if (isClosedCell(position)) {
            final Cell openedCell = playerBoard.openCell(position);
            doSolve(new CellWithPosition(openedCell, position));
        }
    }

    private CellWithPosition openFirstCell(final PlayerBoard playerBoard, final BoardDimension boardDimension) {
        final int startRow = random.nextInt(boardDimension.rows());
        final int startColumn = random.nextInt(boardDimension.columns());

        final Position position = new Position(startRow, startColumn);
        final Cell openedCell = playerBoard.openCell(position);

        board[startRow][startColumn] = openedCell;
        return new CellWithPosition(openedCell, position);
    }

    private boolean isClosedCell(Position position) {
        return board[position.row()][position.col()] == ClosedSeaCell.INSTANCE;
    }

    private boolean isMinedCell(Position position) {
        return board[position.row()][position.col()] == MinedCell.INSTANCE;
    }

    private void markMine(final Position position) {
        if (isClosedCell(position)) {
            logger.trace("Marking mine: {}", position);
            board[position.row()][position.col()] = new MinedCell();
        }
    }

}
