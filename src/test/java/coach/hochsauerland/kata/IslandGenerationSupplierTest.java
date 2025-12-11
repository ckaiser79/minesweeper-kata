package coach.hochsauerland.kata;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.slf4j.Logger;

import java.util.function.Consumer;

import static coach.hochsauerland.kata.Type.LANDSCAPE;
import static coach.hochsauerland.kata.Type.SAFE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.slf4j.LoggerFactory.getLogger;

class IslandGenerationSupplierTest {

    private static final Logger logger = getLogger(IslandGenerationSupplierTest.class);

    private Consumer<Type[][]> supplier;

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5}) // more and test become flaky
    void generateIsland_ManuelReview(int expectedIslandSize) {

        supplier = new SimpleIslandGenerationSupplier(expectedIslandSize);

        final Type[][] types = new  Type[][]{
                new Type[] { SAFE,SAFE,SAFE,SAFE,SAFE,},
                new Type[] { SAFE,SAFE,SAFE,SAFE,SAFE,},
                new Type[] { SAFE,SAFE,SAFE,SAFE,SAFE,},
                new Type[] { SAFE,SAFE,SAFE,SAFE,SAFE,},
                new Type[] { SAFE,SAFE,SAFE,SAFE,SAFE,},
        };

        supplier.accept(types);

        int islandSize = 0;
        for(int x = 0; x < types.length; x++){
            for(int y = 0; y < types[x].length; y++){
                if(types[x][y] == LANDSCAPE){
                    islandSize++;
                }
            }
        }

        logger.info("island size: " + islandSize);
        logger.info("cells: \n" + BoardDebuggingUtils.asString(types));
        
        assertThat(islandSize).isEqualTo(expectedIslandSize);

    }


}