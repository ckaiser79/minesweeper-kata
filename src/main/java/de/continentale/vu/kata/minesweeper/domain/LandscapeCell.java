package de.continentale.vu.kata.minesweeper.domain;

public record LandscapeCell() implements Cell {

    public static final LandscapeCell INSTANCE = new LandscapeCell();

}
