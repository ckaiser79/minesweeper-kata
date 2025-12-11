package coach.hochsauerland.kata;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BoardFactoryTest {

    private BoardFactory board = new BoardFactory(3,3);

    @Test
    void createPlayerBoard() {

        final var playerBoard = board.createPlayerBoard();
        board.placeMine(0,0);

        int adjacentMines = playerBoard.openCell(0,0);
        assertThat(adjacentMines).isEqualTo(0);
    }
}