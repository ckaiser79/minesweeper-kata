package coach.hochsauerland.kata.solver;


import coach.hochsauerland.kata.domain.BoardDimension;
import coach.hochsauerland.kata.domain.Cell;
import coach.hochsauerland.kata.MineExplodedException;
import coach.hochsauerland.kata.domain.OnCellOpenRequestListener;
import coach.hochsauerland.kata.domain.PlayerBoard;
import coach.hochsauerland.kata.domain.Position;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.slf4j.LoggerFactory.getLogger;

/**
 * Klasse löst ein Brett automatisch
 */
public class MinesweeperPuzzleSolvingService {

    private static final Logger logger = getLogger(MinesweeperPuzzleSolvingService.class);

    private final Random random = new Random();
    private final PlayerBoard playerBoard;

    private final List<OnCellOpenRequestListener> onCellOpenRequestListeners = new ArrayList<>();
    private GameBoard gameBoard;

    public MinesweeperPuzzleSolvingService(final PlayerBoard playerBoard) {
        this.playerBoard = playerBoard;
    }

    // Instead of the table a tree might be better, since it is
    // easier to traverse

    public void solve() throws MineExplodedException {

        gameBoard = new GameBoard(playerBoard);
        final CellWithPosition cell = openRandomCell(playerBoard, gameBoard);
        gameBoard.set(cell.position(), cell.cell());

        try {
            SolveConsumer consumer = new SolveConsumer(playerBoard, gameBoard);
            consumer.accept(cell);
        } finally {
            logger.info("gameBoard\n{}", gameBoard);
        }
    }

    private CellWithPosition openRandomCell(final PlayerBoard playerBoard, final GameBoard gameBoard) {

        final BoardDimension boardDimension = playerBoard.getBoardDimension();

        final int startRow = random.nextInt(boardDimension.rows());
        final int startColumn = random.nextInt(boardDimension.columns());

        final Position startPosition = new Position(startRow, startColumn);

        if (playerBoard.isLandscape(startPosition)) {
            return openRandomCell(playerBoard, gameBoard);
        } else {
            final Cell openedCell = playerBoard.openCell(startPosition);
            gameBoard.set(startPosition, openedCell);

            if (openedCell.adjacentMines() > 0) {
                return openRandomCell(playerBoard, gameBoard);
            } else {
                return new CellWithPosition(openedCell, startPosition);
            }
        }
    }

    public void registerListener(OnCellOpenRequestListener onCellOpenRequestListener) {
        onCellOpenRequestListeners.add(onCellOpenRequestListener);
    }

    public GameBoard getGameBoard() {
        return gameBoard;
    }
}
