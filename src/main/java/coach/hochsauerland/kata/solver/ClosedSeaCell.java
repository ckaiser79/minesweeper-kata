package coach.hochsauerland.kata.solver;

import coach.hochsauerland.kata.domain.Cell;

record ClosedSeaCell() implements Cell {
    public static final ClosedSeaCell INSTANCE = new ClosedSeaCell();
}
