package de.continentale.vu.kata.minesweeper.solver;

import de.continentale.vu.kata.minesweeper.MineExplodedException;
import de.continentale.vu.kata.minesweeper.domain.BoardDimension;
import de.continentale.vu.kata.minesweeper.domain.Game;
import de.continentale.vu.kata.minesweeper.domain.PlayerBoard;
import de.continentale.vu.kata.minesweeper.domain.Position;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.RepeatedTest;

import static org.assertj.core.api.Assertions.assertThat;

class MinesweeperPuzzleSolvingServiceTest {

    private final PlayerBoard playerBoard = new Game().newGame(10,10,10,6);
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
                assertThat(isClosed)
                        .withFailMessage(() -> "" + gameBoard)
                        .isFalse();
            }
        }



    }

}