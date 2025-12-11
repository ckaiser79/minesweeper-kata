package coach.hochsauerland.kata;

import org.slf4j.Logger;

import java.util.Random;
import java.util.function.Consumer;

import static org.slf4j.LoggerFactory.getLogger;

public class IslandGenerationSupplier implements Consumer<Type[][]> {

    private static final Logger logger = getLogger(IslandGenerationSupplier.class);

    private int islandSize;
    private Random islandGenerationRandom = new Random();

    IslandGenerationSupplier() {
        this.islandSize = 0;
    }

    IslandGenerationSupplier(final int islandSize) {
        this.islandSize = islandSize;
    }

    private void generateIsland(final Type[][] cells, final int currentIslandSize) {

        logger.trace(">> generateIsland(cells, {})", currentIslandSize);

        int rows = cells.length;
        int cols = cells[0].length;

        int createdLandscapeCells = 0;

        // Zufälligen Startpunkt für die Insel
        int startRow = islandGenerationRandom.nextInt(rows);
        int startCol = islandGenerationRandom.nextInt(cols);

        for (int i = 0; i < islandSize; i++) {
            int r = startRow + islandGenerationRandom.nextInt(3) - 1; // Nachbarschaft
            int c = startCol + islandGenerationRandom.nextInt(3) - 1;

            if (r >= 0 && r < rows && c >= 0 && c < cols) {
                cells[r][c] = Type.LANDSCAPE;
                createdLandscapeCells++;
            }
        }

        final int newIslandSize = currentIslandSize + createdLandscapeCells;
        logger.debug(":: newIslandSize / islandSize = {} / {}", newIslandSize,islandSize);

        if (newIslandSize < islandSize) {
            generateIsland(cells, newIslandSize);
        }

        logger.trace("<< generateIsland(cells, {})",  currentIslandSize);

    }

    @Override
    public void accept(final Type[][] types) {
        generateIsland(types,0);
    }
}
