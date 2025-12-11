package coach.hochsauerland.kata;

interface Cell {
    default int adjacentMines() { return -1; }
}
