package coach.hochsauerland.kata;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

class SimpleIslandGenerationSupplier implements Consumer<BoardFactory> {

    private final int expectedIslandSize;
    private final Random random = new Random();

    SimpleIslandGenerationSupplier(int expectedIslandSize) {
        this.expectedIslandSize = expectedIslandSize;
    }

    @Override
    public void accept(final BoardFactory boardFactory) {
        acceptTypes(boardFactory.getCells());
    }

    public void acceptTypes(Type[][] types) {

        int rows = types.length;
        int cols = types[0].length;

        if (expectedIslandSize <= 0) {
            return;
        }

        // Startpunkt für die Insel
        int startX = random.nextInt(rows);
        int startY = random.nextInt(cols);
        types[startX][startY] = Type.LANDSCAPE;

        int placed = 1;
        List<int[]> frontier = new ArrayList<>();
        frontier.add(new int[]{startX, startY});

        while (placed < expectedIslandSize && !frontier.isEmpty()) {
            int[] current = frontier.remove(random.nextInt(frontier.size()));
            List<int[]> neighbors = getSafeNeighbors(types, current[0], current[1]);

            if (!neighbors.isEmpty()) {
                int[] next = neighbors.get(random.nextInt(neighbors.size()));
                types[next[0]][next[1]] = Type.LANDSCAPE;
                frontier.add(next);
                placed++;
            }
        }

    }


    private List<int[]> getSafeNeighbors(Type[][] types, int x, int y) {
        int rows = types.length;
        int cols = types[0].length;
        List<int[]> neighbors = new ArrayList<>();

        int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};
        for (int[] d : directions) {
            int nx = x + d[0];
            int ny = y + d[1];
            if (nx >= 0 && nx < rows && ny >= 0 && ny < cols && types[nx][ny] == Type.SAFE) {
                neighbors.add(new int[]{nx, ny});
            }
        }
        return neighbors;
    }

}


