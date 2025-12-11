package coach.hochsauerland.kata;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class BoardSolverTest {

    private PlayerBoard playerBoard = new Game().newGame(10,10,10,6);
    private BoardSolver boardSolver;

    @Disabled
    @Test
    void solve() {

        boardSolver = new BoardSolver();
        Type[][] result = boardSolver.solve(playerBoard);

        playerBoard.validate(result);

    }

}