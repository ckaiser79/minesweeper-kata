package de.continentale.vu.kata.minesweeper.solver;

import de.continentale.vu.kata.minesweeper.domain.Cell;

record ClosedSeaCell() implements Cell {
    public static final ClosedSeaCell INSTANCE = new ClosedSeaCell();
}
