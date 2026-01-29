package de.continentale.vu.kata.minesweeper.swing;

import de.continentale.vu.kata.minesweeper.MineExplodedException;
import de.continentale.vu.kata.minesweeper.domain.BoardDimension;
import de.continentale.vu.kata.minesweeper.domain.Game;
import de.continentale.vu.kata.minesweeper.domain.OnCellOpenRequestListener;
import de.continentale.vu.kata.minesweeper.domain.PlayerBoard;
import de.continentale.vu.kata.minesweeper.domain.Position;
import de.continentale.vu.kata.minesweeper.solver.CellWithPosition;
import de.continentale.vu.kata.minesweeper.solver.MinesweeperPuzzleSolvingService;
import org.slf4j.Logger;

import javax.swing.*;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.util.Arrays;

import static java.util.Objects.requireNonNull;
import static org.slf4j.LoggerFactory.getLogger;

public class MinesweeperFrame extends JFrame {


    class BoardCanvas extends JPanel implements OnCellOpenRequestListener {

        private static final Color ZERO_MINES_BACKGROUND = new Color(0, 200, 10);


        static class ButtonMouseListener extends MouseAdapter {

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

                logger.info(evt.getComponent().isEnabled() + ", button " + evt.getButton());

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

        public static void revealMinesAdjacent(final JButton source, final int adjacentMines) {
            source.setText("" + adjacentMines);
            source.setFont(new Font("Arial", Font.BOLD, 16));
            source.setBackground(Color.GRAY);
        }

        public static void revealZeroMinesAdjacent(final JButton source) {
            source.setText("");
            source.setBackground(ZERO_MINES_BACKGROUND);
        }

        private static final Color LAND_BACKGROUND = new Color(0, 120, 0);
        private static final Color SEA_BACKGROUND = new Color(0, 200, 255);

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
                    btn.addMouseListener(new ButtonMouseListener(BoardCanvas.this, buttons));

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

            if (adjacentMines == 0) {
                revealZeroMinesAdjacent(button);
            }

            if (adjacentMines > 0) {
                revealMinesAdjacent(button, adjacentMines);
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                logger.info("Interrupted");
            }

        }
    }

    private static final Logger logger = getLogger("FRAME");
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
