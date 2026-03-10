package de.continentale.vu.kata.minesweeper.swing;

import javax.swing.*;
import java.awt.*;

final class ButtonUtils {

    private static final Color ZERO_MINES_BACKGROUND = new Color(0, 200, 10);

    private ButtonUtils() {

    }

    public static void revealMinesAdjacent(final JButton source, final int adjacentMines) {
        source.setText("" + adjacentMines);
        source.setFont(new Font("Arial", Font.BOLD, 16));
        source.setBackground(Color.GRAY);
    }

    public static void revealZeroMinesAdjacent(final JButton source) {
        source.setText("");
        source.setBackground(ZERO_MINES_BACKGROUND);
    }
}
