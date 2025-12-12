package coach.hochsauerland.kata;

import coach.hochsauerland.kata.solver.CellWithPosition;

/**
 * If a cell has been "clicked", this listener is fired to update the
 * GUI Elements.
 */
public interface OnCellOpenRequestListener {

    void onCellOpened(final CellWithPosition cellWithPosition);
}
