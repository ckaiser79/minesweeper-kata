package coach.hochsauerland.kata.solver;

import coach.hochsauerland.kata.Cell;

record MinedCell() implements Cell {
    public static final MinedCell INSTANCE = new MinedCell();

}
