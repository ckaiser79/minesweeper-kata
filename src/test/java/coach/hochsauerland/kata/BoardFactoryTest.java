package coach.hochsauerland.kata;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BoardFactoryTest {

    private final BoardFactory board = new BoardFactory(3,3);

    @Test
    void createPlayerBoard() {

        final var playerBoard = board.createPlayerBoard();
        board.placeMine(new Position(0,0));

        SeaCell seaCell = (SeaCell) playerBoard.openCell(0,0);
        assertThat(seaCell.adjacentMines()).isZero();
    }
}