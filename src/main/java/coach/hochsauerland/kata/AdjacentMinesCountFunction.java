package coach.hochsauerland.kata;

import java.util.function.Function;

class AdjacentMinesCountFunction implements Function<Position, Integer> {

    private final PlayerBoard playerBoard;

    public AdjacentMinesCountFunction(final PlayerBoard playerBoard) {
        this.playerBoard = playerBoard;
    }

    @Override
    public Integer apply(final Position position) {

        return -1;
    }
}
