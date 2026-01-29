package de.continentale.vu.kata.minesweeper.swing;

import de.continentale.vu.kata.minesweeper.domain.PlayerBoard;
import de.continentale.vu.kata.minesweeper.solver.MinesweeperPuzzleSolvingService;

import javax.swing.*;

public class MinesweeperFrame extends JFrame {

    private BoardCanvas boardCanvas;

    public static void main(String[] args) {
        new MinesweeperFrame();
    }

    public MinesweeperFrame() {
        super("Minesweeper");

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        boardCanvas = new BoardCanvas();
        add(boardCanvas);

        final MinesweeperMenuBar menubar = new MinesweeperMenuBar(this);
        menubar.addMenuItem("new game", this::resetGame);
        menubar.addMenuItem("solve puzzle", this::solvePuzzle);

        setJMenuBar(menubar);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

    }


    void solvePuzzle() {

        final PlayerBoard playerBoard = boardCanvas.getPlayerBoard();
        final var service = new MinesweeperPuzzleSolvingService(playerBoard);


        service.registerListener(boardCanvas);

    }

    void resetGame() {

        remove(boardCanvas);
        boardCanvas = new BoardCanvas();
        add(boardCanvas);

        pack();

    }




}
