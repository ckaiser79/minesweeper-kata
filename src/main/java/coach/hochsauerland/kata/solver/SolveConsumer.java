package coach.hochsauerland.kata.solver;

import coach.hochsauerland.kata.Cell;
import coach.hochsauerland.kata.MineExplodedException;
import coach.hochsauerland.kata.PlayerBoard;
import coach.hochsauerland.kata.Position;
import org.slf4j.Logger;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Stream;

import static org.slf4j.LoggerFactory.getLogger;

public class SolveConsumer implements Consumer<CellWithPosition> {

    private static final Logger logger = getLogger(SolveConsumer.class);

    private Set<Position> fieldsWithAdjacentMines = new HashSet<>();

    private final PlayerBoard playerBoard;
    private final GameBoard gameBoard;

    public SolveConsumer(final PlayerBoard playerBoard, final GameBoard gameBoard) {
        this.playerBoard = playerBoard;
        this.gameBoard = gameBoard;
    }

    @Override
    public void accept(final CellWithPosition cell) {
        fieldsWithAdjacentMines.clear();

        doSolve(cell); // initiales Feld

        // finde startposition mit angrenzenden Minen, die offen sind
        // prüfe und gehe auf weiteres Feld mit angrenzenden Minen,
       logger.info("" + fieldsWithAdjacentMines);

       Set<Position> copy = new HashSet<>(fieldsWithAdjacentMines);
       fieldsWithAdjacentMines.stream().forEach(item -> copy.add(item));

       copy.stream().forEach(position -> doSolve(new CellWithPosition(gameBoard.get(position), position)));

    }

    private void doSolve(final CellWithPosition source) throws MineExplodedException {

        // open all neighbours
        final Position[] adjacentToSource = playerBoard.neighboursInBoardRange(source.position());

        if(noClosedNeighbourAvailable(adjacentToSource)) {
            fieldsWithAdjacentMines.remove(source.position());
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

            fieldsWithAdjacentMines.add(source.position());

            final long countClosedFields = Stream.of(adjacentToSource).filter(this::isClosedCell).count();
            final long countMinedFields = Stream.of(adjacentToSource).filter(this::isMinedCell).count();

            logger.debug("countClosedFields: {}, countMinedFields: {}",
                    countClosedFields, countMinedFields);

            Stream.of(adjacentToSource).filter(this::isClosedCell).forEach(position -> {

                // all neighbours are mines
                if (countClosedFields + countMinedFields == adjacentMines) {
                    final Position[] neighbours = playerBoard.neighboursInBoardRange(position);
                    Stream.of(neighbours).filter(this::isClosedCell).forEach(this::markMine);
                }
                // all mines are found
                else if (countMinedFields == adjacentMines) {
                    final Position[] neighbours = playerBoard.neighboursInBoardRange(position);
                    Stream.of(neighbours).filter(this::isClosedCell).forEach(this::openAndSolve);
                }
            });
        }
    }

    private boolean noClosedNeighbourAvailable(final Position[] adjacentToSource) {
        return Stream.of(adjacentToSource).filter(this::isClosedCell).findAny().isEmpty();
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

        logger.debug("Opening: {} -> {}", position, gameBoard.get(position));

        if (isClosedCell(position)) {
            //logger.debug("\n{}", playerBoard);

            final Cell openedCell = playerBoard.openCell(position);
            gameBoard.set(position, openedCell);

            doSolve(new CellWithPosition(openedCell, position));
        }
    }

}
