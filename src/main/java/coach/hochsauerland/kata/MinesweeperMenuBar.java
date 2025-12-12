package coach.hochsauerland.kata;

import javax.swing.*;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;

class MinesweeperMenuBar extends JMenuBar {

    private final JMenu gameMenu = new JMenu("Minesweeper");
private final JFrame parent;

    MinesweeperMenuBar(final JFrame parent) {
        this.parent = parent;

        final JMenu quitMenu = new JMenu("Quit");
        quitMenu.addMenuListener(
                new MenuListener() {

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
                }
        );

        add(gameMenu);
        add(quitMenu);
    }

    private static void closeApplication(final JFrame parent) {
        parent.dispatchEvent(new java.awt.event.WindowEvent(parent, java.awt.event.WindowEvent.WINDOW_CLOSING));
    }

    public void addMenuItem(final String text, final Runnable action) {

        final JMenuItem item = new JMenuItem(text);

        item.addActionListener(e -> {
            action.run();
        });

        gameMenu.add(item);
    }

}
