package coach.hochsauerland.kata.solver;

import coach.hochsauerland.kata.domain.BoardDimension;
import coach.hochsauerland.kata.domain.Cell;
import coach.hochsauerland.kata.domain.LandscapeCell;
import coach.hochsauerland.kata.domain.PlayerBoard;
import coach.hochsauerland.kata.domain.Position;
import coach.hochsauerland.kata.domain.SeaCell;

import java.util.stream.Stream;

public class GameBoard {

    private final Cell[][] board;

    public GameBoard(final PlayerBoard playerBoard) {

        final BoardDimension boardDimension = playerBoard.getBoardDimension();

        this.board = new Cell
                [boardDimension.rows()]
                [boardDimension.columns()];

        initBoard(boardDimension, playerBoard);
    }

    private void initBoard(final BoardDimension boardDimension,
                           final PlayerBoard playerBoard) {

        for (int i = 0; i < boardDimension.rows(); i++) {
            for (int j = 0; j < boardDimension.columns(); j++) {

                final var pos = new Position(i, j);
                board[i][j] = playerBoard.isLandscape(pos) ? LandscapeCell.INSTANCE : ClosedSeaCell.INSTANCE;

            }
        }
    }


    public void set(Position position, Cell cell) {
        board[position.row()][position.col()] = cell;
    }

    public Cell get(final Position position) {
        return board[position.row()][position.col()];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("|").append("-".repeat(board.length)).append("|\n");

        Stream.of(board).forEach(row -> {
            sb.append("|");

            Stream.of(row).forEach(col -> {
                if (col instanceof LandscapeCell) {
                    sb.append("L");
                } else if (col instanceof ClosedSeaCell) {
                    sb.append(" ");
                } else if (col instanceof MinedCell) {
                    sb.append("M");
                } else if (col instanceof SeaCell) {
                    sb.append(col.adjacentMines());
                } else {
                    sb.append("?");
                }

            });
            sb.append("|");
            sb.append("\n");
        });

        sb.append("|").append("-".repeat(board.length)).append("|\n");

        return sb.toString();
    }
}
