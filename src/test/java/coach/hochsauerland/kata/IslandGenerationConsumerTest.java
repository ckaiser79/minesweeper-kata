package coach.hochsauerland.kata;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.slf4j.Logger;

import java.util.function.Consumer;

import static coach.hochsauerland.kata.Type.LANDSCAPE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.slf4j.LoggerFactory.getLogger;

class IslandGenerationConsumerTest {

    private static final Logger logger = getLogger(IslandGenerationConsumerTest.class);

    private Consumer<BoardFactory> supplier;

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5}) // more and test become flaky
    void generateIsland_ManuelReview(int expectedIslandSize) {

        BoardFactory boardFactory = new BoardFactory(5, 5);
        supplier = new SimpleIslandGenerationConsumer(expectedIslandSize);


        supplier.accept(boardFactory);
        final var types = boardFactory.getCells();

        int islandSize = 0;
        for(int x = 0; x < types.length; x++){
            for(int y = 0; y < types[x].length; y++){
                if(types[x][y] == LANDSCAPE){
                    islandSize++;
                }
            }
        }

        logger.info("island size: {}", islandSize);
        logger.info("cells: \n{}", BoardDebuggingUtils.asString(types));
        
        assertThat(islandSize).isEqualTo(expectedIslandSize);

    }


}