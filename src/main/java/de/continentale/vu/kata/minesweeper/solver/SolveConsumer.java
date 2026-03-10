package de.continentale.vu.kata.minesweeper.solver;

import de.continentale.vu.kata.minesweeper.domain.Cell;
import de.continentale.vu.kata.minesweeper.MineExplodedException;
import de.continentale.vu.kata.minesweeper.domain.PlayerBoard;
import de.continentale.vu.kata.minesweeper.domain.Position;
import org.slf4j.Logger;

import java.util.function.Consumer;
import java.util.stream.Stream;

import static org.slf4j.LoggerFactory.getLogger;

public class SolveConsumer implements Consumer<CellWithPosition> {

    private static final Logger logger = getLogger(SolveConsumer.class);

    private final CellsToReview cellsToReview = new CellsToReview();
    private final PlayerBoard playerBoard;
    private final GameBoard gameBoard;
    private int maxRepetitions = 20;

    public SolveConsumer(final PlayerBoard playerBoard, final GameBoard gameBoard) {
        this.playerBoard = playerBoard;
        this.gameBoard = gameBoard;
    }

    public void setMaxRepetitions(final int maxRepetitions) {
        this.maxRepetitions = maxRepetitions;
    }

    @Override
    public void accept(final CellWithPosition cell) {

        cellsToReview.clear();
        cellsToReview.add(cell.position());

        int counter = 0;
        while (shouldContinueResolving(counter)) {
            reviewGameBoard(counter);
            counter++;
        }

        logger.debug("Reviewset contains: {}", cellsToReview);

    }

    private boolean shouldContinueResolving(final int counter) {
        return !cellsToReview.isEmpty() && counter < maxRepetitions;
    }

    private void reviewGameBoard(final int counter) {
        logger.info("Start review of {} items, counter={}", cellsToReview.size(), counter);
        cellsToReview.copyAsStream()
                .forEach(position -> doSolve(new CellWithPosition(gameBoard.get(position), position)));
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
        if (logger.isDebugEnabled()) {
            logger.debug("source: {}, position: {}, adjacentMines: {}", source.cell().name(), source.position(), adjacentMines);
        }

        if (adjacentMines == 0) {
            openAllNeighbours(adjacentToSource);
        } else {

            cellsToReview.add(source.position());

            final long countClosedFields = Stream.of(adjacentToSource).filter(this::isClosedCell).count();
            final long countMinedFields = Stream.of(adjacentToSource).filter(this::isMinedCell).count();

            logger.debug("countClosedFields: {}, countMinedFields: {}",
                    countClosedFields, countMinedFields);

            Stream.of(adjacentToSource)
                    .filter(this::isClosedCell)
                    .forEach(position ->
                            handleIdentifieableCells(position, countMinedFields, adjacentMines, countClosedFields)
                    );
        }

        logger.trace("<< doSolve({})", source);

    }

    private void handleIdentifieableCells(final Position position, final long countMinedFields, final int adjacentMines, final long countClosedFields) {
        // all mines are found
        if (countMinedFields == adjacentMines) {
            openAndSolve(position);
        }
        // all neighbours are mines
        else if (countClosedFields + countMinedFields == adjacentMines) {
            markMine(position);
        }
    }

    private void openAllNeighbours(final Position[] adjacentToSource) {
        final Stream<Position> positions = Stream.of(adjacentToSource);
        positions.filter(this::isClosedCell).forEach(this::openAndSolve);
    }

    private boolean containsClosedCell(final Position[] adjacentToSource) {
        return Stream.of(adjacentToSource).anyMatch(this::isClosedCell);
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
