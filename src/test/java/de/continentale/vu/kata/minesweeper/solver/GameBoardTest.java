package de.continentale.vu.kata.minesweeper.solver;

import de.continentale.vu.kata.minesweeper.domain.Cell;
import de.continentale.vu.kata.minesweeper.domain.LandscapeCell;
import de.continentale.vu.kata.minesweeper.domain.PlayerBoard;
import de.continentale.vu.kata.minesweeper.domain.Position;
import de.continentale.vu.kata.minesweeper.domain.Type;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class GameBoardTest {

    private final PlayerBoard playerBoard = new PlayerBoard(new Type[][]{
            new Type[] { Type.SAFE,Type.SAFE,Type.SAFE },
            new Type[] { Type.LANDSCAPE,Type.SAFE,Type.MINE },
            new Type[] { Type.SAFE,Type.SAFE,Type.SAFE }
    });

    @Test
    void setAndGet() {
        final GameBoard gameBoard = new GameBoard(playerBoard);
        var position = new Position(0, 0);
        final Cell cell = MinedCell.INSTANCE;
        gameBoard.set(position, cell);

        assertThat(gameBoard.get(position)).isEqualTo(cell);
        assertThat(gameBoard.get(new Position(0,1))).isEqualTo(ClosedSeaCell.INSTANCE);
        assertThat(gameBoard.get(new Position(1,0))).isEqualTo(LandscapeCell.INSTANCE);

        assertThat(gameBoard.get(new Position(1,2))).isEqualTo(ClosedSeaCell.INSTANCE);
    }

}