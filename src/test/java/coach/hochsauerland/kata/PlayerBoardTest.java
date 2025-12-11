package coach.hochsauerland.kata;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PlayerBoardTest {

    private PlayerBoard playerBoard = new PlayerBoard(new Type[][]{
            new Type[]{Type.MINE, Type.SAFE, Type.SAFE},
            new Type[]{Type.MINE, Type.LANDSCAPE, Type.SAFE},
            new Type[]{Type.MINE, Type.LANDSCAPE, Type.SAFE},
    });

    @Test
    void openCell_withMine() {
        assertThatThrownBy(() -> playerBoard.openCell(0,0)).isInstanceOf(MineExplodedException.class);
    }

    @Test
    void openCell_withMine_NotRepeatable() {
        assertThatThrownBy(() -> playerBoard.openCell(0,0)).isInstanceOf(MineExplodedException.class);
        assertThatThrownBy(() -> playerBoard.openCell(0,1)).isInstanceOf(GameNotRunningException.class);
    }

    @Test
    void openCell_withLandscape() {
        Cell cell = playerBoard.openCell(1,1);
        assertThat(cell).isInstanceOf(LandscapeCell.class);
    }

}