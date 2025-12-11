package coach.hochsauerland.kata;

interface Cell {
    default int getAdjacentMines() { return -1; }
}
