package coach.hochsauerland.kata.solver;

import coach.hochsauerland.kata.MineExplodedException;
import coach.hochsauerland.kata.domain.Game;
import coach.hochsauerland.kata.domain.PlayerBoard;
import org.junit.jupiter.api.RepeatedTest;

class MinesweeperPuzzleSolvingServiceTest {

    private PlayerBoard playerBoard = new Game().newGame(10,10,10,6);
    private MinesweeperPuzzleSolvingService minesweeperPuzzleSolvingService;

    @RepeatedTest(10)
    void solve() {

        minesweeperPuzzleSolvingService = new MinesweeperPuzzleSolvingService(playerBoard);

        try {
            minesweeperPuzzleSolvingService.solve();
        } catch (MineExplodedException e) {
            // NOOP
        }


    }

}