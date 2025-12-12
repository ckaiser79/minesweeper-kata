package coach.hochsauerland.kata.solver;

import coach.hochsauerland.kata.Cell;
import coach.hochsauerland.kata.MineExplodedException;
import coach.hochsauerland.kata.PlayerBoard;
import coach.hochsauerland.kata.Position;
import org.slf4j.Logger;

import java.util.function.Consumer;
import java.util.stream.Stream;

import static org.slf4j.LoggerFactory.getLogger;

public class SolveConsumer implements Consumer<CellWithPosition> {

    private static final Logger logger = getLogger(SolveConsumer.class);

    private final CellsToReview cellsToReview = new CellsToReview();
    private final PlayerBoard playerBoard;
    private final GameBoard gameBoard;
    private int maxRepetiotions = 20;

    public SolveConsumer(final PlayerBoard playerBoard, final GameBoard gameBoard) {
        this.playerBoard = playerBoard;
        this.gameBoard = gameBoard;
    }

    public void setMaxRepetiotions(final int maxRepetiotions) {
        this.maxRepetiotions = maxRepetiotions;
    }

    @Override
    public void accept(final CellWithPosition cell) {

        cellsToReview.clear();
        cellsToReview.add(cell.position());

        int counter = 0;
        while (!cellsToReview.isEmpty() && counter < maxRepetiotions) {
            logger.info("Start review of {} items, counter={}", cellsToReview.size(), counter);
            cellsToReview.copyAsStream()
                    .forEach(position -> doSolve(new CellWithPosition(gameBoard.get(position), position)));
            counter++;
        }

        logger.debug("Set: {}", cellsToReview);

    }


    private void doSolve(final CellWithPosition source) throws MineExplodedException {

        logger.trace(">> doSolve({})", source);

        // open all neighbours
        final Position[] adjacentToSource = playerBoard.neighboursInBoardRange(source.position());

        if (!containsClosedCell(adjacentToSource)) {
            cellsToReview.remove(source.position());
            return;
        }

        final int adjacentMines = source.cell().adjacentMines();
        logger.debug("source: {}, position: {}, adjacentMines: {}", source.cell().name(), source.position(), adjacentMines);

        if (adjacentMines == 0) {

            final Stream<Position> positions = Stream.of(adjacentToSource);
            positions
                    .filter(this::isClosedCell)
                    .forEach(this::openAndSolve);

        } else {

            cellsToReview.add(source.position());

            Stream.of(adjacentToSource).filter(this::isClosedCell).forEach(position -> {

                final long countClosedFields = Stream.of(adjacentToSource).filter(this::isClosedCell).count();
                final long countMinedFields = Stream.of(adjacentToSource).filter(this::isMinedCell).count();

                logger.debug("countClosedFields: {}, countMinedFields: {}",
                        countClosedFields, countMinedFields);

                // all mines are found
                if (countMinedFields == adjacentMines) {
                    openAndSolve(position);
                }
                // all neighbours are mines
                else if (countClosedFields + countMinedFields == adjacentMines) {
                    markMine(position);
                }
            });
        }

        logger.trace("<< doSolve({})", source);

    }

    private boolean containsClosedCell(final Position[] adjacentToSource) {
        return Stream.of(adjacentToSource).filter(this::isClosedCell).findAny().isPresent();
    }


    private void markMine(final Position position) {
        if (isClosedCell(position)) {
            logger.trace("Marking mine: {}", position);
            gameBoard.set(position, MinedCell.INSTANCE);
        }
    }

    private boolean isMinedCell(Position position) {
        return gameBoard.get(position) == MinedCell.INSTANCE;
    }

    private boolean isClosedCell(Position position) {
        return gameBoard.get(position) == ClosedSeaCell.INSTANCE;
    }

    private void openAndSolve(Position position) {

        logger.trace(">> openAndResolve({})", position);

        if (isClosedCell(position)) {

            final Cell openedCell = playerBoard.openCell(position);
            gameBoard.set(position, openedCell);

            doSolve(new CellWithPosition(openedCell, position));
        }
    }

}
