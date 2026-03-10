package de.continentale.vu.kata.minesweeper.domain;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.slf4j.LoggerFactory.getLogger;

class GameTest {

    private static final Logger logger = getLogger(GameTest.class);

    @Test
    void newGame_10x10_10_Mines_5sizedIsland() {

        final var playerBoard = new Game().newGame(10,10,10,5);

        assertThat(playerBoard).isNotNull();
        logger.info("playerBoard = {}", playerBoard);

    }

}