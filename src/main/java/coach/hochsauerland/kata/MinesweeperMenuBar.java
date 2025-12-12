package coach.hochsauerland.kata;

import javax.swing.*;

class MinesweeperMenuBar extends JMenuBar {

    private final JMenu gameMenu = new JMenu("Minesweeper");
private final JFrame parent;

    MinesweeperMenuBar(final JFrame parent) {
        this.parent = parent;
        add(gameMenu);
    }

    public void addMenuItem(final String text, final Runnable action) {

        final JMenuItem item = new JMenuItem(text);

        item.addActionListener(e -> {
            action.run();
        });

        gameMenu.add(item);
    }

}
