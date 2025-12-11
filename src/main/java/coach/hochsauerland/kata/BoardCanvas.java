package coach.hochsauerland.kata;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.net.URL;
import java.util.Arrays;

import static java.util.Objects.requireNonNull;

class BoardCanvas extends JPanel {

    private static final Color LAND_BACKGROUND = new Color(0, 120, 0);
    private static final Color SEA_BACKGROUND = new Color(0,200,255);
    private static final Color ZERO_MINES_BACKGROUND = new Color(0, 200, 10);


    private final transient PlayerBoard playerBoard;
    private final JButton[][] buttons;

    BoardCanvas(final PlayerBoard playerBoard) {

        final BoardDimension boardDimension = playerBoard.getBoardDimensions();

        this.playerBoard = playerBoard;
        this.buttons = new JButton[boardDimension.rows()][boardDimension.columns()];
        setLayout(new GridLayout(boardDimension.rows(), boardDimension.columns()));

        initBoard();
    }

    private void disableAllButtons() {

        for (int i = 0; i < buttons.length; i++) {
            for (int j = 0; j < buttons[i].length; j++) {
                buttons[i][j].setEnabled(false);
            }
        }

    }

    private void initBoard() {
        final int rows = playerBoard.getBoardDimensions().rows();
        final int columns = playerBoard.getBoardDimensions().columns();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                final JButton btn = new JButton();
                btn.setBackground(SEA_BACKGROUND);
                btn.setPreferredSize(new Dimension(50, 50));

                final Position position = new Position(i, j);

                if (playerBoard.isLandscape(position)) {
                    btn.setBackground(LAND_BACKGROUND);
                    btn.setEnabled(false);
                } else {
                    btn.addActionListener(this::handleClick);
                }

                buttons[i][j] = btn;
                add(btn);
            }
        }
    }

    void handleClick(final Position position, final Position lastPosition) {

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

                final Position[] neighbours = positionsInBoardRange(position);
                Arrays.stream(neighbours).forEach(neighbour -> handleClick(neighbour, position));
            }
        }


    }

    private void revealMinesAdjacent(final JButton source, final int adjacentMines) {
        source.setText("" + adjacentMines);
        source.setFont(new Font("Arial", Font.BOLD, 16));
        source.setBackground(Color.GRAY);
    }

    private void handleClick(ActionEvent e) {

        final int rows = playerBoard.getBoardDimensions().rows();
        final int columns = playerBoard.getBoardDimensions().columns();

        JButton source = (JButton) e.getSource();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (buttons[i][j] == source) {

                    try {
                        final var position = new Position(i, j);
                        final var cell = playerBoard.openCell(position);

                        final int adjacentMines = cell.adjacentMines();

                        if (adjacentMines == 0) {

                            revealZeroMinesAdjacent(source);

                            final Position[] neighbours = positionsInBoardRange(position);

                            for (Position neighbour : neighbours) {
                                handleClick(neighbour, position);
                            }

                        } else {
                            revealMinesAdjacent(source, adjacentMines);
                        }

                    }
                    catch(MineExplodedException ex) {

                        JOptionPane.showMessageDialog(this, ex.getMessage());

                        final URL resource = getClass().getResource("/images/mine.png");
                        requireNonNull(resource);

                        final var mineIcon = new ImageIcon(resource);

                        // Größe anpassen, damit Icon sichtbar ist
                        Image scaled = mineIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
                        source.setIcon(new ImageIcon(scaled));
                        source.setText(""); // Text entfernen

                        disableAllButtons();
                    }

                    source.setEnabled(false);
                }
            }
        }
    }

    private static void revealZeroMinesAdjacent(final JButton source) {
        source.setText("");
        source.setBackground(ZERO_MINES_BACKGROUND);
    }

    private Position[] positionsInBoardRange(final Position position) {
        final BoardDimension boardDimension = playerBoard.getBoardDimensions();

        return Arrays.stream(position.possibleNeighbours())
                .filter(this::isInBoardRangeMin)
                .filter(neighbour -> isInBoardRangeMax(neighbour, boardDimension))
                .filter(neighbour -> !playerBoard.isLandscape(neighbour))
                .toArray(Position[]::new);

    }

    static void showNewGame() {

        final JFrame frame = new JFrame("Minesweeper");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        final var playerBoard = new Game().newGame(10,10,10,5);

        frame.add(new BoardCanvas(playerBoard));
        frame.setJMenuBar(new MinesweeperMenuBar(frame, BoardCanvas::showNewGame));

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }


    private boolean isInBoardRangeMax(final Position neighbour, final BoardDimension boardDimensions) {
        return neighbour.row() < boardDimensions.rows() && neighbour.col() < boardDimensions.columns();
    }

    private boolean isInBoardRangeMin(final Position neighbour) {
        return neighbour.row() >= 0 && neighbour.col() >= 0;
    }
}

