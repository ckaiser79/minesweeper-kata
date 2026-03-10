package de.continentale.vu.kata.minesweeper.swing;

import javax.swing.*;

class MinesweeperMenuBar extends JMenuBar {

    private final JMenu gameMenu = new JMenu("Minesweeper");

    public MinesweeperMenuBar(final JFrame parent) {

        final JMenu quitMenu = new JMenu("Quit");
        quitMenu.addMenuListener(new QuitMenuEventListener(parent));

        add(gameMenu);
        add(quitMenu);
    }


    public void addMenuItem(final String text, final Runnable action) {

        final JMenuItem item = new JMenuItem(text);

        item.addActionListener(e -> action.run());

        gameMenu.add(item);
    }

}
