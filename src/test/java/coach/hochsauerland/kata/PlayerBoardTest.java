package coach.hochsauerland.kata;

import org.junit.jupiter.api.Test;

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

}