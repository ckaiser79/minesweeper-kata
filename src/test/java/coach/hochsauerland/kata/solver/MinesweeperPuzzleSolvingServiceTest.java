package coach.hochsauerland.kata.solver;

import coach.hochsauerland.kata.MineExplodedException;
import coach.hochsauerland.kata.domain.BoardDimension;
import coach.hochsauerland.kata.domain.Game;
import coach.hochsauerland.kata.domain.PlayerBoard;
import coach.hochsauerland.kata.domain.Position;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.RepeatedTest;

import static org.assertj.core.api.Assertions.assertThat;

class MinesweeperPuzzleSolvingServiceTest {

    private PlayerBoard playerBoard = new Game().newGame(10,10,10,6);
    private MinesweeperPuzzleSolvingService minesweeperPuzzleSolvingService;

    @Disabled("manual")
    @RepeatedTest(10)
    void solve() {

        minesweeperPuzzleSolvingService = new MinesweeperPuzzleSolvingService(playerBoard);

        try {
            minesweeperPuzzleSolvingService.solve();
        } catch (MineExplodedException e) {
            // NOOP
        }

        final GameBoard gameBoard = minesweeperPuzzleSolvingService.getGameBoard();
        final BoardDimension boardDimension = playerBoard.getBoardDimension();

        for (int i = 0; i < boardDimension.rows(); i++) {
            for (int j = 0; j < boardDimension.columns(); j++) {
                final boolean isClosed = (gameBoard.get(new Position(i,j)) instanceof ClosedSeaCell);
                assertThat(isClosed).isFalse().withFailMessage(() -> "" + gameBoard);
            }
        }



    }

}