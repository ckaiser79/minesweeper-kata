package coach.hochsauerland.kata;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AdjacentMinesCountBiFunctionTest {

    private static final Position POSITION_MIDDLE = new Position(1, 1);

    private final AdjacentMinesCountBiFunction function = new AdjacentMinesCountBiFunction();

    private final BoardFactory boardFactory=new BoardFactory(3,3);

    @Test
    void apply_countZero() {
        final var playerBoard = boardFactory.createPlayerBoard();
        int count = function.apply(playerBoard, POSITION_MIDDLE);
        assertThat(count).isZero();
    }

    @Disabled
    @Test
    void apply_countOne() {
        final var playerBoard = boardFactory.createPlayerBoard();
        int count = function.apply(playerBoard, POSITION_MIDDLE);
        assertThat(count).isOne();
    }

    @Disabled
    @Test
    void apply_countThree() {
        final var playerBoard = boardFactory.createPlayerBoard();
        int count = function.apply(playerBoard, POSITION_MIDDLE);
        assertThat(count).isEqualTo(3);
    }

}