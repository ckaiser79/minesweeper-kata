package de.continentale.vu.kata.minesweeper.swing;

import de.continentale.vu.kata.minesweeper.MineExplodedException;
import de.continentale.vu.kata.minesweeper.domain.PlayerBoard;
import de.continentale.vu.kata.minesweeper.domain.Position;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.util.Arrays;

import static de.continentale.vu.kata.minesweeper.swing.ButtonUtils.revealMinesAdjacent;
import static de.continentale.vu.kata.minesweeper.swing.ButtonUtils.revealZeroMinesAdjacent;
import static java.util.Objects.requireNonNull;

public class ButtonMouseListener extends MouseAdapter {

    private final BoardCanvas boardCanvas;
    private final JButton[][] buttons;
    private final PlayerBoard playerBoard;

    public ButtonMouseListener(final BoardCanvas boardCanvas, final JButton[][] buttons) {
        this.boardCanvas = requireNonNull(boardCanvas);
        this.buttons = requireNonNull(buttons);

        this.playerBoard = boardCanvas.getPlayerBoard();
    }

    @Override
    public void mouseClicked(final MouseEvent evt) {

        if (!evt.getComponent().isEnabled()) {
            return;
        }

        final JButton source = (JButton) evt.getSource();

        if (SwingUtilities.isRightMouseButton(evt)) {
            markMineSuspected(source);
        }
        if (SwingUtilities.isLeftMouseButton(evt)) {

            final Position positionOfButton = loadSourcePosition(source);

            try {

                final var cell = playerBoard.openCell(positionOfButton);
                final int adjacentMines = cell.adjacentMines();

                if (adjacentMines == 0) {
                    revealSafeArea(source, positionOfButton);
                } else {
                    revealMinesAdjacent(source, adjacentMines);
                }

            } catch (MineExplodedException ex) {

                JOptionPane.showMessageDialog(boardCanvas, ex.getMessage());

                revealMine(source);

                disableAllButtons();
            }

            source.setEnabled(false);
        }
    }

    private void revealSafeArea(final JButton source, final Position positionOfButton) {
        revealZeroMinesAdjacent(source);

        final Position[] neighbours = playerBoard.neighboursInBoardRange(positionOfButton);

        for (Position neighbour : neighbours) {
            handleClick(neighbour, positionOfButton);
        }
    }

    private void markMineSuspected(final JButton source) {
        revealMine(source);
        source.setBackground(Color.RED);
        source.setEnabled(false);
    }

    private void handleClick(final Position position, final Position lastPosition) {

        // exit recursion
        if (position == null)
            return;

        JButton source = buttons[position.row()][position.col()];
        if (source.isEnabled()) {

            final var cell = playerBoard.openCell(position);
            final int adjacentMines = cell.adjacentMines();


            if (adjacentMines > 0) {
                revealMinesAdjacent(source, adjacentMines);
                handleClick(lastPosition, null);
            }

            if (adjacentMines == 0) {

                revealZeroMinesAdjacent(source);
                source.setEnabled(false);

                final Position[] neighbours = playerBoard.neighboursInBoardRange(position);
                Arrays.stream(neighbours).forEach(neighbour -> handleClick(neighbour, position));
            }
        }

    }


    private void revealMine(final JButton source) {
        final URL resource = getClass().getResource("/images/mine.png");
        requireNonNull(resource);

        final var mineIcon = new ImageIcon(resource);

        // Größe anpassen, damit Icon sichtbar ist
        Image scaled = mineIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        source.setIcon(new ImageIcon(scaled));
        source.setText(""); // Text entfernen
    }


    private Position loadSourcePosition(final JButton source) {

        final var boardDimension = playerBoard.getBoardDimension();

        for (int i = 0; i < boardDimension.rows(); i++) {
            for (int j = 0; j < boardDimension.columns(); j++) {
                if (buttons[i][j] == source) {
                    return new Position(i, j);
                }
            }
        }

        throw new IllegalArgumentException("unknown position for " + source);
    }

    private void disableAllButtons() {

        for (final JButton[] button : buttons) {
            for (final JButton jButton : button) {
                jButton.setEnabled(false);
            }
        }

    }

}
