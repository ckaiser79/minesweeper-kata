package de.continentale.vu.kata.minesweeper.solver;

import de.continentale.vu.kata.minesweeper.domain.Position;
import org.slf4j.Logger;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Stream;

import static org.slf4j.LoggerFactory.getLogger;

public class CellsToReview {

    private static final Logger logger = getLogger(CellsToReview.class);
    private final Set<Position> fieldsWithAdjacentMines = new HashSet<>();

    public void add(Position position) {
        fieldsWithAdjacentMines.add(position);
    }

    public void remove(Position position) {
        logger.info("remove from set {}, size is now {}", position, fieldsWithAdjacentMines.size());
        fieldsWithAdjacentMines.remove(position);
    }

    public void clear() {
        fieldsWithAdjacentMines.clear();
    }

    public Stream<Position> copyAsStream() {
        final Set<Position> copy = new HashSet<>(fieldsWithAdjacentMines);
        copy.addAll(fieldsWithAdjacentMines);

        return copy.stream();
    }

    public boolean isEmpty() {
        return fieldsWithAdjacentMines.isEmpty();
    }


    public int size() {
        return fieldsWithAdjacentMines.size();
    }

    @Override
    public String toString() {
        return  fieldsWithAdjacentMines.toString();
    }
}
