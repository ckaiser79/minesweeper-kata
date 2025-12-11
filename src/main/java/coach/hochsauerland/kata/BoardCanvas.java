package coach.hochsauerland.kata;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

class BoardCanvas extends JPanel {

    public static final Color LAND_BACKGROUND = new Color(0, 120, 0);
    public static final Color SEA_BACKGROUND = new Color(0,200,255);
    private final Type[][] cells;
    private final JButton[][] buttons;

    BoardCanvas(Type[][] cells) {
        this.cells = cells;
        this.buttons = new JButton[cells.length][cells[0].length];
        setLayout(new GridLayout(cells.length, cells[0].length));
        initBoard();
    }

    private void initBoard() {
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                JButton btn = new JButton();
                btn.setBackground(SEA_BACKGROUND);
                btn.setPreferredSize(new Dimension(50, 50));

                if (cells[i][j] == Type.LANDSCAPE) {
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
        JButton source = (JButton) e.getSource();
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                if (buttons[i][j] == source) {
                    switch (cells[i][j]) {
                        case SAFE -> source.setText(" ");
                        case MINE -> source.setText("M");
                        case LANDSCAPE -> source.setText("L");
                    }
                    source.setEnabled(false);
                }
            }
        }
    }

    static void show(Type[][] cells) {
        JFrame frame = new JFrame("Minesweeper");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new BoardCanvas(cells));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

}

