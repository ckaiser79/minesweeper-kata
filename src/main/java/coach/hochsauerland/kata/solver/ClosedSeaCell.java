package coach.hochsauerland.kata.solver;

import coach.hochsauerland.kata.Cell;

record ClosedSeaCell() implements Cell {
    public static final ClosedSeaCell INSTANCE = new ClosedSeaCell();
}
