package coach.hochsauerland.kata.solver;

import coach.hochsauerland.kata.Cell;
import coach.hochsauerland.kata.LandscapeCell;
import coach.hochsauerland.kata.PlayerBoard;
import coach.hochsauerland.kata.Position;
import coach.hochsauerland.kata.Type;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class GameBoardTest {

    private GameBoard gameBoard;
    private PlayerBoard playerBoard = new PlayerBoard(new Type[][]{
            new Type[] { Type.SAFE,Type.SAFE,Type.SAFE },
            new Type[] { Type.LANDSCAPE,Type.SAFE,Type.MINE },
            new Type[] { Type.SAFE,Type.SAFE,Type.SAFE }
    });

    @Test
    void setAndGet() {
        gameBoard = new GameBoard(playerBoard);
        var position = new Position(0, 0);
        final Cell cell = MinedCell.INSTANCE;
        gameBoard.set(position, cell);

        assertThat(gameBoard.get(position)).isEqualTo(cell);
        assertThat(gameBoard.get(new Position(0,1))).isEqualTo(ClosedSeaCell.INSTANCE);
        assertThat(gameBoard.get(new Position(1,0))).isEqualTo(LandscapeCell.INSTANCE);

        assertThat(gameBoard.get(new Position(1,2))).isEqualTo(ClosedSeaCell.INSTANCE);
    }

}