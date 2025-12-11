package coach.hochsauerland.kata;

import java.util.function.Consumer;

public class IslandGenerationSupplier implements Consumer<Type[][]> {

    private int islandSize;

    IslandGenerationSupplier() {
        this.islandSize = 0;
    }

    IslandGenerationSupplier(final int islandSize) {
        this.islandSize = islandSize;
    }

    private void generateIsland(Type[][] cells) {
        int rows = cells.length;
        int cols = cells[0].length;
        java.util.Random random = new java.util.Random();

        int currentIslandSize = 0;

        // Zufälligen Startpunkt für die Insel
        int startRow = random.nextInt(rows);
        int startCol = random.nextInt(cols);

        for (int i = 0; i < islandSize; i++) {
            int r = startRow + random.nextInt(3) - 1; // Nachbarschaft
            int c = startCol + random.nextInt(3) - 1;

            if (r >= 0 && r < rows && c >= 0 && c < cols) {
                cells[r][c] = Type.LANDSCAPE;
                currentIslandSize++;
            }
        }

    }

    @Override
    public void accept(final Type[][] types) {
        generateIsland(types);
    }
}
