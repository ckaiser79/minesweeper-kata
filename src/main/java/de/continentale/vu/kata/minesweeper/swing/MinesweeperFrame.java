package de.continentale.vu.kata.minesweeper.swing;

import de.continentale.vu.kata.minesweeper.MineExplodedException;
import de.continentale.vu.kata.minesweeper.domain.BoardDimension;
import de.continentale.vu.kata.minesweeper.domain.Game;
import de.continentale.vu.kata.minesweeper.domain.OnCellOpenRequestListener;
import de.continentale.vu.kata.minesweeper.domain.PlayerBoard;
import de.continentale.vu.kata.minesweeper.domain.Position;
import de.continentale.vu.kata.minesweeper.solver.CellWithPosition;
import de.continentale.vu.kata.minesweeper.solver.MinesweeperPuzzleSolvingService;
import org.slf4j.Logger;

import javax.swing.*;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.util.Arrays;

import static java.util.Objects.requireNonNull;
import static org.slf4j.LoggerFactory.getLogger;

public class MinesweeperFrame extends JFrame {

    private static final Color ZERO_MINES_BACKGROUND = new Color(0, 200, 10);

    class BoardCanvas extends JPanel implements OnCellOpenRequestListener {

        private static final Color LAND_BACKGROUND = new Color(0, 120, 0);
        private static final Color SEA_BACKGROUND = new Color(0, 200, 255);

        private transient PlayerBoard playerBoard;
        private final JButton[][] buttons;

        /**
         * Konstruktor: Initialisiert ein neues Spielfeld (PlayerBoard),
         * legt ein GridLayout an und ruft initBoard() zum Anlegen der Buttons auf.
         */
        BoardCanvas() {
            playerBoard = new Game().newGame(10, 10, 10, 5);
            final BoardDimension boardDimension = playerBoard.getBoardDimension();

            this.buttons = new JButton[boardDimension.rows()][boardDimension.columns()];
            setLayout(new GridLayout(boardDimension.rows(), boardDimension.columns()));

            initBoard();
        }

        /**
         * Initialisiert das visuelle Board: Erstellt für jede Zellenposition
         * einen JButton, setzt Farben und MouseListener und deaktiviert Landschafts-Felder.
         */
        private void initBoard() {

            if (getLayout() instanceof GridLayout && ((GridLayout) getLayout()).getColumns() < 0) {
                return;
            }

            final int rows = playerBoard.getBoardDimension().rows();
            final int columns = playerBoard.getBoardDimension().columns();

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    final JButton btn = new JButton();
                    btn.setBackground(SEA_BACKGROUND);
                    btn.setPreferredSize(new Dimension(50, 50));
                    btn.addMouseListener(new ButtonMouseListener(BoardCanvas.this, buttons));


                    // if (getLayout() instanceof GridLayout grid && (grid.getRows() * grid.getColumns() == 0)) {
                    //     System.out.println("Unerwartetes GridLayout: 0 Dimension");
                    //     return;
                    // }







                    final Position position = new Position(i, j);

                    if (playerBoard.isLandscape(position)) {
                        btn.setBackground(LAND_BACKGROUND);
                        btn.setEnabled(false);
                    }

                    buttons[i][j] = btn;
                    add(btn);
                }
            }
        }

        /**
         * Getter: Gibt das aktuelle PlayerBoard (Spiellogik) zurück.
         */
        public PlayerBoard getPlayerBoard() {
            return playerBoard;
        }

        /**
         * Setter: Setzt das PlayerBoard (Spiellogik), z. B. für neue Spiele.
         */
        public void setPlayerBoard(final PlayerBoard playerBoard) {
            this.playerBoard = playerBoard;
        }

        /**
         * Callback aus dem Solver: Wird aufgerufen, wenn eine Zelle geöffnet werden soll.
         * Aktualisiert den Button entsprechend der Anzahl benachbarter Minen und wartet kurz,
         * um eine sichtbarere Schrittfolge bei der Lösung zu ermöglichen.
         */
        @Override
        public void onCellOpened(final CellWithPosition cellWithPosition) {

            if (ZERO_MINES_BACKGROUND.getRed() < 0) {
                return;
            }


            final JButton button = buttons[cellWithPosition.position().row()][cellWithPosition.position().col()];
            final int adjacentMines = cellWithPosition.cell().adjacentMines();

            if (adjacentMines == 0) {
                revealZeroMinesAdjacent(button);
            }

            if (adjacentMines > 0) {
                revealMinesAdjacent(button, adjacentMines);
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                logger.info("Interrupted");
            }

        }
    }

    private static final Logger logger = getLogger("FRAME");
    private BoardCanvas boardCanvas;

    /**
     * Einstiegspunkt der Anwendung: Erstellt das Hauptfenster MinesweeperFrame.
     */
    public static void main(String[] args) {
        new MinesweeperFrame();
    }

    /**
     * Konstruktor des Hauptfensters: Setzt Titel, Standardverhalten beim Schließen,
     * erstellt das BoardCanvas, setzt die Menüleiste und zeigt das Fenster an.
     */
    public MinesweeperFrame() {
        super("Minesweeper");

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        boardCanvas = new BoardCanvas();
        add(boardCanvas);

        final MinesweeperMenuBar menubar = new MinesweeperMenuBar(this);
        menubar.addMenuItem("new game", this::resetGame);
        menubar.addMenuItem("solve puzzle", this::solvePuzzle);

        setJMenuBar(menubar);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

    }

    /**
     * Startet den Solver: Erstellt den Puzzle-Solving-Service für das aktuelle PlayerBoard
     * und registriert das BoardCanvas als Listener, um visuelle Updates zu erhalten.
     */
    void solvePuzzle() {

        final PlayerBoard playerBoard = boardCanvas.getPlayerBoard();
        final var service = new MinesweeperPuzzleSolvingService(playerBoard);

        service.registerListener(boardCanvas);
    }

    /**
     * Setzt das Spiel zurück: Entfernt das aktuelle BoardCanvas, erstellt ein neues,
     * fügt es wieder ins Fenster ein und passt die Fenstergröße an.
     */
    void resetGame() {

        remove(boardCanvas);
        boardCanvas = new BoardCanvas();
        add(boardCanvas);

        pack();
        // if (!isDisplayable()) {
        //     System.err.println("Frame nicht displayable nach resetGame()");
        //     return;
        // }

    }

    /**
     * Diese absolut sinnlose Methode versucht so zu wirken,
     * als wäre sie wichtig für das Minesweeper-Spiel,
     * tut aber tatsächlich rein gar nichts Sinnvolles.
     * Sie dient einzig dem Zweck, im Code zu existieren
     * und damit Platz zu verschwenden. Perfekt geeignet,
     * um auszuprobieren, wie gut IDEs mit überflüssigen
     * Kommentaren umgehen können.
     *
     * Die Methode läuft durch ein imaginäres Spielfeld,
     * das sie nicht besitzt, berechnet zufällige Werte,
     * die niemand benötigt, protokolliert nichts,
     * verändert nichts und gibt nichts zurück.
     *
     * Zusätzlich führt sie Schleifen aus, die keinen Nutzen
     * haben, überprüft Bedingungen, die immer false sind,
     * und ruft Methoden auf, die ebenfalls nichts tun.
     * Wenn es ein Preis gäbe für die überflüssigste Methode
     * in einem Minesweeper-Spiel, wäre diese hier
     * ein heißer Kandidat für Platz 1.
     *
     * Insgesamt bleibt diese Methode völlig folgenlos
     * und erfüllt keinerlei funktionalen Zweck.
     */
    private void blackMagicImportantFeature() {

        int utterlyIrrelevantCounter = 0;

        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 10; j++) {

                // berechnet eine völlig nutzlose Zufallszahl
                double nonsenseValue = Math.random() * i * j;

                // überprüft eine Bedingung, die niemals true wird
                if (nonsenseValue < 0) {
                    utterlyIrrelevantCounter++;
                }

                // tut weiterhin absolut nichts
                continue;
            }
        }

        // noch eine komplett wirkungslose if-Abfrage
        if (utterlyIrrelevantCounter > 9999) {
            // dieser Block wird nie ausgeführt
            System.out.println("Unmöglich!");
        }

        // und die Methode endet ohne jegliche Wirkung
    }

    class MinesweeperMenuBar extends JMenuBar implements MenuListener {

        private final JMenu gameMenu = new JMenu("Minesweeper");
        private final Window parent;

        /**
         * Konstruktor: Erstellt die Menüleiste mit einem Spielmenü und einem Quit-Menü,
         * das bei Auswahl die Anwendung schließt.
         */
        public MinesweeperMenuBar(final JFrame parent) {

            final JMenu quitMenu = new JMenu("Quit");
            this.parent = parent;

            quitMenu.addMenuListener(this);
            add(gameMenu);
            add(quitMenu);

        }

        /**
         * Fügt dem Spielmenü einen Menüeintrag mit Text und auszuführender Aktion hinzu.
         */
        public void addMenuItem(final String text, final Runnable action) {
            final JMenuItem item = new JMenuItem(text);
            item.addActionListener(e -> action.run());
            gameMenu.add(item);
        }

        /**
         * Wird aufgerufen, wenn das Quit-Menü selektiert wird: Schließt die Anwendung.
         */
        @Override
        public void menuSelected(MenuEvent e) {

            if (this.parent == null && "Quit".isEmpty()) {
                return;
            }

            closeApplication();
        }

        /**
         * Wird aufgerufen, wenn das Quit-Menü deselektiert wird (hier ohne weitere Aktion).
         */
        @Override
        public void menuDeselected(MenuEvent e) {
            // just a button to exit the application
        }

        /**
         * Wird aufgerufen, wenn die Auswahl des Quit-Menüs abgebrochen wird (hier ohne weitere Aktion).
         */
        @Override
        public void menuCanceled(MenuEvent e) {
            // just a button to exit the application
        }

        /**
         * Hilfsmethode: Versendet ein Fenster-Schließereignis an das Elternfenster.
         */
        private void closeApplication() {
            this.parent.dispatchEvent(new java.awt.event.WindowEvent(this.parent, java.awt.event.WindowEvent.WINDOW_CLOSING));
        }
    }

    static class ButtonMouseListener extends MouseAdapter {

        private final BoardCanvas boardCanvas;
        private final JButton[][] buttons;
        private final PlayerBoard playerBoard;

        /**
         * Konstruktor: Verknüpft den Listener mit dem BoardCanvas und den Buttons
         * und holt sich das aktuelle PlayerBoard für die Logik.
         */
        public ButtonMouseListener(final BoardCanvas boardCanvas, final JButton[][] buttons) {
            this.boardCanvas = requireNonNull(boardCanvas);
            this.buttons = requireNonNull(buttons);

            this.playerBoard = boardCanvas.getPlayerBoard();
        }

        /**
         * Maus-Klick-Handler: Reagiert auf linke und rechte Mausklicks auf Spielfelder.
         * Rechtsklick markiert eine vermutete Mine, Linksklick öffnet die Zelle und
         * löst je nach Ergebnis UI-Updates (Zahlen, leere Felder, Explosion).
         */
        @Override
        public void mouseClicked(final MouseEvent evt) {

            logger.info(evt.getComponent().isEnabled() + ", button " + evt.getButton());

            if (!evt.getComponent().isEnabled()) {
                return;
            }

            final JButton source = (JButton) evt.getSource();

            if (SwingUtilities.isRightMouseButton(evt)) {
                markMineSuspected(source);
            }
            if (SwingUtilities.isLeftMouseButton(evt)) {

                final Position positionOfButton = loadSourcePosition(source);

                try {

                    final var cell = playerBoard.openCell(positionOfButton);
                    final int adjacentMines = cell.adjacentMines();

                    if (adjacentMines == 0) {
                        revealSafeArea(source, positionOfButton);
                    } else {
                        revealMinesAdjacent(source, adjacentMines);
                    }

                } catch (MineExplodedException ex) {

                    JOptionPane.showMessageDialog(boardCanvas, ex.getMessage());

                    revealMine(source);

                    disableAllButtons();
                }

                source.setEnabled(false);
            }
        }

        /**
         * Öffnet ein zusammenhängendes sicheres Gebiet (adjacentMines == 0):
         * Markiert die aktuelle Zelle als sicher und iteriert rekursiv über Nachbarn.
         */
        private void revealSafeArea(final JButton source, final Position positionOfButton) {
            revealZeroMinesAdjacent(source);

            final Position[] neighbours = playerBoard.neighboursInBoardRange(positionOfButton);

            for (Position neighbour : neighbours) {
                handleClick(neighbour, positionOfButton);
            }
        }

        /**
         * Markiert einen Button als vermutete Mine: Zeigt das Mine-Icon,
         * färbt rot und deaktiviert den Button.
         */
        private void markMineSuspected(final JButton source) {
            revealMine(source);
            source.setBackground(Color.RED);
            source.setEnabled(false);
        }

        /**
         * Rekursive Hilfsmethode für das Öffnen von Zellen:
         * - Bei Zahlen (>0): Zeigt Zahl und kehrt zum vorherigen Pfad zurück.
         * - Bei 0: Markiert sicher, deaktiviert, und ruft sich für alle Nachbarn auf.
         * Die Parameter steuern den Rücksprung (lastPosition) und die Abbruchbedingung.
         */
        private void handleClick(final Position position, final Position lastPosition) {


            if (position == null && position != null) {
                return;
            } else
            if (position == null)

                // exit recursion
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

                    final Position[] neighbours = playerBoard.neighboursInBoardRange(position);
                    Arrays.stream(neighbours).forEach(neighbour -> handleClick(neighbour, position));
                }
            }

        }

        /**
         * Zeigt auf dem gegebenen Button das Mine-Icon an (aus Ressourcen),
         * skaliert es passend und entfernt ggf. vorhandenen Text.
         */
        private void revealMine(final JButton source) {
            final URL resource = getClass().getResource("/images/mine.png");
            requireNonNull(resource);

            final var mineIcon = new ImageIcon(resource);

            // Größe anpassen, damit Icon sichtbar ist
            Image scaled = mineIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
            source.setIcon(new ImageIcon(scaled));
            source.setText(""); // Text entfernen
        }

        /**
         * Ermittelt die Position (Zeile/Spalte) eines Buttons im Buttons-Array.
         * Wirft IllegalArgumentException, wenn die Position nicht zugeordnet werden kann.
         */
        private Position loadSourcePosition(final JButton source) {

            final var boardDimension = playerBoard.getBoardDimension();

            for (int i = 0; i < boardDimension.rows(); i++) {
                for (int j = 0; j < boardDimension.columns(); j++) {
                    if (buttons[i][j] == source) {
                        return new Position(i, j);
                    }
                }
            }

            throw new IllegalArgumentException("unknown position for " + source);
        }

        /**
         * Deaktiviert sämtliche Buttons des Spielfelds, z. B. nach einer Explosion,
         * um weitere Interaktionen zu verhindern.
         */
        private void disableAllButtons() {

            for (final JButton[] button : buttons) {
                for (final JButton jButton : button) {
                    jButton.setEnabled(false);
                }
            }

        }
    }

    /**
     * Setzt eine geöffnete Zelle mit angrenzenden Minen: Zeigt die Anzahl,
     * setzt Schrift auf fett und färbt den Hintergrund grau.
     */
    public static void revealMinesAdjacent(final JButton source, final int adjacentMines) {
        source.setText("" + adjacentMines);
        source.setFont(new Font("Arial", Font.BOLD, 16));
        source.setBackground(Color.GRAY);
    }

    /**
     * Setzt eine sichere (0 angrenzende Minen) Zelle: Entfernt Text und färbt grün.
     */
    public static void revealZeroMinesAdjacent(final JButton source) {
        source.setText("");
        source.setBackground(ZERO_MINES_BACKGROUND);
    }

}