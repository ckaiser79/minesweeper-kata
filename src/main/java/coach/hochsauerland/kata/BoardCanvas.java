package coach.hochsauerland.kata;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.net.URL;

import static java.util.Objects.requireNonNull;

class BoardCanvas extends JPanel {

    private static final Color LAND_BACKGROUND = new Color(0, 120, 0);
    private static final Color SEA_BACKGROUND = new Color(0,200,255);
    public static final int BOARD_SIZE = 10;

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

                        source.setText("" + cell.getAdjacentMines());
                        source.setBackground(Color.GRAY);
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

    static void showNewGame() {

        final JFrame frame = new JFrame("Minesweeper");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        frame.add(new BoardCanvas(newGame()));
        frame.setJMenuBar(new MinesweeperMenuBar(frame, BoardCanvas::showNewGame));

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }

    private static PlayerBoard newGame() {

        BoardFactory boardFactory = new BoardFactory(BOARD_SIZE, BOARD_SIZE);

        new SimpleIslandGenerationConsumer(5)
                .andThen(new RandomMineConsumer(10))
                .accept(boardFactory);

        return boardFactory.createPlayerBoard();

    }

}

