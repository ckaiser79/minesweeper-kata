package coach.hochsauerland.kata.swing;

import coach.hochsauerland.kata.domain.PlayerBoard;
import coach.hochsauerland.kata.solver.MinesweeperPuzzleSolvingService;

import javax.swing.*;

public class MinesweeperFrame extends JFrame {

    private BoardCanvas boardCanvas;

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
