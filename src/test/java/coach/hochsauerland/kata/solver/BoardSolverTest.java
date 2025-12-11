package coach.hochsauerland.kata.solver;

import coach.hochsauerland.kata.Game;
import coach.hochsauerland.kata.PlayerBoard;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatNoException;

class BoardSolverTest {

    private PlayerBoard playerBoard = new Game().newGame(10,10,10,6);
    private BoardSolver boardSolver;

    @Disabled
    @Test
    void solve() {

        boardSolver = new BoardSolver(playerBoard);

        assertThatNoException().isThrownBy(() -> boardSolver.solve());

    }

}