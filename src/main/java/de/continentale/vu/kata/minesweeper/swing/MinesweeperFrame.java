package de.continentale.vu.kata.minesweeper.swing;

import de.continentale.vu.kata.minesweeper.domain.PlayerBoard;
import de.continentale.vu.kata.minesweeper.solver.MinesweeperPuzzleSolvingService;

import javax.swing.*;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import java.awt.*;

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

    class MinesweeperMenuBar extends JMenuBar implements MenuListener {

        private final JMenu gameMenu = new JMenu("Minesweeper");
        private final Window parent;

        public MinesweeperMenuBar(final JFrame parent) {

            final JMenu quitMenu = new JMenu("Quit");
            this.parent = parent;

            quitMenu.addMenuListener(this);
            add(gameMenu);
            add(quitMenu);

        }

        public void addMenuItem(final String text, final Runnable action) {
            final JMenuItem item = new JMenuItem(text);
            item.addActionListener(e -> action.run());
            gameMenu.add(item);
        }
        @Override
        public void menuSelected(MenuEvent e) {
            closeApplication();
        }

        @Override
        public void menuDeselected(MenuEvent e) {
            // just a button to exit the application
        }

        @Override
        public void menuCanceled(MenuEvent e) {
            // just a button to exit the application
        }

        private void closeApplication() {
            this.parent.dispatchEvent(new java.awt.event.WindowEvent(this.parent, java.awt.event.WindowEvent.WINDOW_CLOSING));
        }
    }


}
