package de.continentale.vu.kata.minesweeper.domain;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Random;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RandomMineConsumerTest {

    @Mock
    private BoardFactory board;
    private RandomMineConsumer consumer;

    @Disabled("broken")
    @Test
    void shouldPlaceSpecifiedNumberOfMines() {

        when(board.getBoardDimensions()).thenReturn(new BoardDimension(5, 5));

        consumer = new RandomMineConsumer(3);
        consumer.accept(board);

        verify(board, times(3)).placeMine(any(Position.class));
    }

    @Disabled("broken")
    @Test
    void shouldPlaceSpecifiedNumberOfMinesBasedOnDimensions() {

        when(board.getBoardDimensions()).thenReturn(new BoardDimension(60, 60));
        final Random randomMock = mock(Random.class);

        consumer = new RandomMineConsumer(30, randomMock);
        consumer.accept(board);

        verify(randomMock, times(60)).nextInt(60); // 2 * mine count
        verify(board, times(30)).placeMine(any(Position.class));
    }

}