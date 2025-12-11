package coach.hochsauerland.kata.solver;

import coach.hochsauerland.kata.BoardDimension;
import coach.hochsauerland.kata.Cell;
import coach.hochsauerland.kata.LandscapeCell;
import coach.hochsauerland.kata.PlayerBoard;
import coach.hochsauerland.kata.Position;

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

                if (playerBoard.isLandscape(pos)) {
                    board[i][j] = LandscapeCell.INSTANCE;
                } else {
                    board[i][j] = ClosedSeaCell.INSTANCE;
                }

            }
        }
    }


    public void set(Position position, Cell cell) {
        board[position.row()][position.col()] = cell;
    }

    public Cell get(final Position position) {
        return board[position.row()][position.col()];
    }
}
