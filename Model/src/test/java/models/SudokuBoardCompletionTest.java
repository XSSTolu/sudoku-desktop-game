package models;

import org.junit.jupiter.api.Test;
import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SudokuBoardCompletionTest {
    @Test
    void completingLastEmptyCellFinishesGame() {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        // A deterministic valid solution keeps this test independent of the solver.
        for (int y = 0; y < SudokuBoard.BOARD_SIZE; y++) {
            for (int x = 0; x < SudokuBoard.BOARD_SIZE; x++) {
                int value = (y * 3 + y / 3 + x) % 9 + 1;
                if (x != 8 || y != 8) {
                    board.getField(x, y).setValue(value);
                }
            }
        }

        assertTrue(board.isValidSudoku(), "The incomplete board should obey Sudoku rules");
        assertFalse(board.checkEndGame(), "An empty cell must prevent completion");

        board.getField(8, 8).setValue(8);

        assertTrue(board.checkEndGame(), "Filling the final cell correctly should finish the game");
    }
}
