package coach.hochsauerland.kata;

import java.util.Arrays;
import java.util.function.BiFunction;

class AdjacentMinesCountBiFunction implements BiFunction<PlayerBoard, Position, Integer> {

    @Override
    public Integer apply(final PlayerBoard playerBoard, final Position position) {

        final var boardDimensions = playerBoard.getBoardDimensions();

        return Long.valueOf(Arrays.stream(position.possibleNeighbours())
                .filter(neighbour -> neighbour.row() >= 0 && neighbour.col() >= 0)
                .filter(neighbour -> neighbour.row() < boardDimensions.rows() && neighbour.col() < boardDimensions.columns())
                .filter(neighbour -> playerBoard.isMine(neighbour))
                .count()).intValue();
    }
}
