package de.continentale.vu.kata.minesweeper.swing;

import javax.swing.*;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import java.awt.*;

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
