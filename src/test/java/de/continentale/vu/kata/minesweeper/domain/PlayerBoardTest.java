package de.continentale.vu.kata.minesweeper.domain;

import de.continentale.vu.kata.minesweeper.GameNotRunningException;
import de.continentale.vu.kata.minesweeper.MineExplodedException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PlayerBoardTest {

    private final PlayerBoard playerBoard = new PlayerBoard(new Type[][]{
            new Type[]{Type.MINE, Type.SAFE, Type.SAFE},
            new Type[]{Type.MINE, Type.LANDSCAPE, Type.SAFE},
            new Type[]{Type.MINE, Type.LANDSCAPE, Type.SAFE},
    });

    @Test
    void openCell_withMine() {
        assertThatThrownBy(() -> playerBoard.openCell(new Position(0,0))).isInstanceOf(MineExplodedException.class);
    }

    @Test
    void openCell_withMine_NotRepeatable() {
        assertThatThrownBy(() -> playerBoard.openCell(new Position(0,0))).isInstanceOf(MineExplodedException.class);
        assertThatThrownBy(() -> playerBoard.openCell(new Position(0,1))).isInstanceOf(GameNotRunningException.class);
    }

    @Test
    void openCell_withLandscape() {
        Cell cell = playerBoard.openCell(new Position(1,1));
        assertThat(cell).isInstanceOf(LandscapeCell.class);
    }

    @Test
    void isMine_true() {
        assertThat(playerBoard.isMine(new Position(0,0))).isTrue();
    }

    @Test
    void isMine_false() {
        assertThat(playerBoard.isMine(new Position(0,1))).isFalse();
        assertThat(playerBoard.isMine(new Position(0,2))).isFalse();

    }

    @Test
    void isLandscape_false() {
        assertThat(playerBoard.isLandscape(new Position(0,0))).isFalse();
        assertThat(playerBoard.isLandscape(new Position(0,1))).isFalse();
    }

    @Test
    void isLandscape_true() {
        assertThat(playerBoard.isLandscape(new Position(1,1))).isTrue();
    }

}