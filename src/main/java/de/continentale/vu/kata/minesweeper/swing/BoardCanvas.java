package de.continentale.vu.kata.minesweeper.swing;


import de.continentale.vu.kata.minesweeper.domain.BoardDimension;
import de.continentale.vu.kata.minesweeper.domain.Game;
import de.continentale.vu.kata.minesweeper.MineExplodedException;
import de.continentale.vu.kata.minesweeper.domain.OnCellOpenRequestListener;
import de.continentale.vu.kata.minesweeper.domain.PlayerBoard;
import de.continentale.vu.kata.minesweeper.domain.Position;
import de.continentale.vu.kata.minesweeper.solver.CellWithPosition;
import org.slf4j.Logger;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.net.URL;
import java.util.Arrays;

import static java.util.Objects.requireNonNull;
import static org.slf4j.LoggerFactory.getLogger;

class BoardCanvas extends JPanel implements OnCellOpenRequestListener {

    private static final Logger logger = getLogger(BoardCanvas.class);

    private static final Color LAND_BACKGROUND = new Color(0, 120, 0);
    private static final Color SEA_BACKGROUND = new Color(0,200,255);

    private transient PlayerBoard playerBoard;
    private final JButton[][] buttons;

    BoardCanvas() {

        playerBoard = new Game().newGame(10, 10, 10, 5);
        final BoardDimension boardDimension = playerBoard.getBoardDimension();

        this.buttons = new JButton[boardDimension.rows()][boardDimension.columns()];
        setLayout(new GridLayout(boardDimension.rows(), boardDimension.columns()));

        initBoard();
    }

    private void initBoard() {
        final int rows = playerBoard.getBoardDimension().rows();
        final int columns = playerBoard.getBoardDimension().columns();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                final JButton btn = new JButton();
                btn.setBackground(SEA_BACKGROUND);
                btn.setPreferredSize(new Dimension(50, 50));
                btn.addMouseListener(new ButtonMouseListener(this, buttons));

                final Position position = new Position(i, j);

                if (playerBoard.isLandscape(position)) {
                    btn.setBackground(LAND_BACKGROUND);
                    btn.setEnabled(false);
                }

                buttons[i][j] = btn;
                add(btn);
            }
        }
    }

    public PlayerBoard getPlayerBoard() {
        return playerBoard;
    }

    public void setPlayerBoard(final PlayerBoard playerBoard) {
        this.playerBoard = playerBoard;
    }

    @Override
    public void onCellOpened(final CellWithPosition cellWithPosition) {

        final JButton button = buttons[cellWithPosition.position().row()][cellWithPosition.position().col()];
        final int adjacentMines = cellWithPosition.cell().adjacentMines();

        if(adjacentMines == 0) {
            ButtonUtils.revealZeroMinesAdjacent(button);
        }

        if(adjacentMines > 0) {
            ButtonUtils.revealMinesAdjacent(button, adjacentMines);
        }

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            logger.info("Interrupted");
        }

    }
}

