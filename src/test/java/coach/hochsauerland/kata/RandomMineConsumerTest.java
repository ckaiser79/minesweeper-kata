package coach.hochsauerland.kata;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class RandomMineConsumerTest {


    @Mock
    private BoardFactory board;
    private RandomMineConsumer consumer;

    @Test
    void shouldPlaceSpecifiedNumberOfMines() {

        consumer = new RandomMineConsumer(3);
        consumer.accept(board);

        verify(board, times(3)).placeMine(anyInt(), anyInt());
    }

}