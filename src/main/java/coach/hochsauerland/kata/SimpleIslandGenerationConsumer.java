package coach.hochsauerland.kata;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

class SimpleIslandGenerationConsumer implements Consumer<BoardFactory> {

    private final int expectedIslandSize;
    private final Random random = new Random();

    SimpleIslandGenerationConsumer(int expectedIslandSize) {
        this.expectedIslandSize = expectedIslandSize;
    }

    @Override
    public void accept(final BoardFactory boardFactory) {
        acceptTypes(boardFactory);
    }

    public void acceptTypes(final BoardFactory boardFactory) {

        if (expectedIslandSize <= 0) {
            return;
        }

        final var  types =  boardFactory.getCells();
        final var boardDimension = boardFactory.getBoardDimensions();

        // Startpunkt für die Insel
        int startX = random.nextInt(boardDimension.rows());
        int startY = random.nextInt(boardDimension.columns());
        final var startPosition = new Position(startX, startY);
        boardFactory.placeLandscape(startPosition);

        types[startX][startY] = Type.LANDSCAPE;

        int placed = 1;
        List<int[]> frontier = new ArrayList<>();
        frontier.add(new int[]{startX, startY});

        while (placed < expectedIslandSize && !frontier.isEmpty()) {
            int[] current = frontier.remove(random.nextInt(frontier.size()));
            List<int[]> neighbors = getSafeNeighbors(boardFactory, current[0], current[1]);

            if (!neighbors.isEmpty()) {
                int[] next = neighbors.get(random.nextInt(neighbors.size()));
                types[next[0]][next[1]] = Type.LANDSCAPE;
                frontier.add(next);
                placed++;
            }
        }

    }


    private List<int[]> getSafeNeighbors(final BoardFactory boardFactory, int x, int y) {

        final var boardDimension = boardFactory.getBoardDimensions();
        final List<int[]> neighbors = new ArrayList<>();

        final int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};

        for (int[] d : directions) {

            int nx = x + d[0];
            int ny = y + d[1];

            final Position pos = new Position(nx, ny);

            if (nx >= 0 && nx < boardDimension.rows() && ny >= 0 && ny < boardDimension.columns() && boardFactory.isSafeSeaCell(pos)) {
                neighbors.add(new int[]{nx, ny});
            }
        }

        return neighbors;
    }

}


