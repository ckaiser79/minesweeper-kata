package de.continentale.vu.kata.minesweeper;

public class MineExplodedException extends RuntimeException {

    public MineExplodedException() {
        super("Mine found!");
    }
}
