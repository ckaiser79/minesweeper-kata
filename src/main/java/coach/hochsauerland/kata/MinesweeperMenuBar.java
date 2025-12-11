package coach.hochsauerland.kata;

import javax.swing.*;

public class MinesweeperMenuBar extends JMenuBar {

    MinesweeperMenuBar(final JFrame parent, final Runnable restartAction) {
        JMenu gameMenu = new JMenu("Spiel");
        JMenuItem restartItem = new JMenuItem("Neu starten");

        restartItem.addActionListener(e -> {
            parent.dispose();
            restartAction.run();
        });

        gameMenu.add(restartItem);
        add(gameMenu);
    }

}
