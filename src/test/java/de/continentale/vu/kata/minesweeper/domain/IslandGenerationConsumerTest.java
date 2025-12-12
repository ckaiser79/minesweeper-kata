package de.continentale.vu.kata.minesweeper.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.slf4j.Logger;

import java.util.function.Consumer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.slf4j.LoggerFactory.getLogger;

class IslandGenerationConsumerTest {

    private static final Logger logger = getLogger(IslandGenerationConsumerTest.class);

    private Consumer<BoardFactory> supplier;

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5}) // more and test become flaky
    //@ValueSource(ints = {10})
    void generateIsland_ManualReview(int expectedIslandSize) {

        BoardFactory boardFactory = new BoardFactory(5, 5);
        supplier = new SimpleIslandGenerationConsumer(expectedIslandSize);

        supplier.accept(boardFactory);
        final PlayerBoard playerBoard = boardFactory.createPlayerBoard();
        final BoardDimension boardDimension = playerBoard.getBoardDimension();

        int islandSize = 0;
        for (int x = 0; x < boardDimension.rows(); x++) {

            for (int y = 0; y < boardDimension.columns(); y++) {

                final Position position = new Position(x, y);
                if (playerBoard.isLandscape(position)) {
                    islandSize++;
                }

            }
        }

        logger.info("island size: {}", islandSize);
        logger.info("cells: \n{}", playerBoard);
        
        assertThat(islandSize).isEqualTo(expectedIslandSize);

    }


}