package de.continentale.vu.kata.minesweeper.swing;

import javax.swing.*;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;

record QuitMenuEventListener(JFrame parent) implements MenuListener {

    @Override
    public void menuSelected(MenuEvent e) {
        closeApplication(parent);
    }

    @Override
    public void menuDeselected(MenuEvent e) {
    }

    @Override
    public void menuCanceled(MenuEvent e) {
    }

    private void closeApplication(final JFrame parent) {
        parent.dispatchEvent(new java.awt.event.WindowEvent(parent, java.awt.event.WindowEvent.WINDOW_CLOSING));
    }
}
