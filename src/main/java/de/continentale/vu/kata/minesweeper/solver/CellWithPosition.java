package de.continentale.vu.kata.minesweeper.solver;

import de.continentale.vu.kata.minesweeper.domain.Cell;
import de.continentale.vu.kata.minesweeper.domain.Position;

public record CellWithPosition(Cell cell, Position position) {
}
