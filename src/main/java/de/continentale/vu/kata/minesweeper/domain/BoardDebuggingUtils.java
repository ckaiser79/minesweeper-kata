package de.continentale.vu.kata.minesweeper.domain;

import java.util.Arrays;

class BoardDebuggingUtils {

    private BoardDebuggingUtils() {

    }

    /**
     * Output for debugging testcases
     */
    public static String asString(Type[][] cells) {
        final var sb = new StringBuilder();

        sb.append("-".repeat(cells.length)).append('\n');

        Arrays.stream(cells).forEach(cell -> {
            Arrays.stream(cell).forEach(cellType -> {
                switch (cellType) {
                    case SAFE -> sb.append(' ');
                    case MINE -> sb.append('M');
                    case LANDSCAPE -> sb.append('L');
                }
            });
            sb.append('\n');
        });

        sb.append("-".repeat(cells.length)).append('\n');

        return sb.toString();
    }

}
