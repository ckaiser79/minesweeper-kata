package coach.hochsauerland.kata;

import java.util.function.BiFunction;

class AdjacentMinesCountBiFunction implements BiFunction<PlayerBoard, Position, Integer> {

    @Override
    public Integer apply(final PlayerBoard playerBoard, final Position position) {
        return 0;
    }
}
