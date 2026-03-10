package de.continentale.vu.kata.minesweeper.solver;

import de.continentale.vu.kata.minesweeper.domain.Cell;

record MinedCell() implements Cell {
    public static final MinedCell INSTANCE = new MinedCell();

}
