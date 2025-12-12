package coach.hochsauerland.kata;

/**
 * If a cell has been "clicked", this listener is fired to update the
 * GUI Elements.
 */
public interface OnCellOpenRequestListener {

    void onCellOpened(Position position);
}
