package coach.hochsauerland.kata;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

class BoardCanvas extends JPanel {

    public static final Color LAND_BACKGROUND = new Color(0, 120, 0);
    public static final Color SEA_BACKGROUND = new Color(0,200,255);
    private final PlayerBoard playerBoard;
    private final JButton[][] buttons;

    BoardCanvas(final PlayerBoard playerBoard) {
        this.playerBoard = playerBoard;
        this.buttons = new JButton[playerBoard.getRows()][playerBoard.getColumns()];
        setLayout(new GridLayout(playerBoard.getRows(), playerBoard.getColumns()));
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
        final int rows = playerBoard.getRows();
        final int columns = playerBoard.getColumns();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                JButton btn = new JButton();
                btn.setBackground(SEA_BACKGROUND);
                btn.setPreferredSize(new Dimension(50, 50));

                if (playerBoard.isLandscape(i,j)) {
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
        final int rows = playerBoard.getRows();
        final int columns = playerBoard.getColumns();

        JButton source = (JButton) e.getSource();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (buttons[i][j] == source) {

                    try {
                        playerBoard.openCell(i, j);
                        source.setText("");
                        source.setBackground(Color.GRAY);
                    }
                    catch(MineExplodedException ex) {
                        JOptionPane.showMessageDialog(this, ex.getMessage());
                        final var mineIcon = new ImageIcon(getClass().getResource("/images/mine.png"));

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

    static void show(final PlayerBoard playerBoard) {
        JFrame frame = new JFrame("Minesweeper");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new BoardCanvas(playerBoard));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

}

