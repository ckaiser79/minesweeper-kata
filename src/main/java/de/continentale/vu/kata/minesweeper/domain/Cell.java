package de.continentale.vu.kata.minesweeper.domain;

public interface Cell {
    default int adjacentMines() { return -1; }
    default String name() { return getClass().getSimpleName(); }
}
