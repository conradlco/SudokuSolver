package org.conradlco.games.sudoku.game;

import java.util.Arrays;
import java.util.List;

public class SudokuLibrary {

    private SudokuLibrary() { }

    public static List<SudokuBoard> allExamples() {
       return Arrays.asList(
               easyBoard1(),
               mediumBoard1(),
               hardBoard1(),
               expertBoard1(),
               expertBoard2(),
               puzzler1a(),
               puzzler1b(),
               puzzler1c()
       );
    }

    public static SudokuBoard easyBoard1() {
        Integer[][] board = new Integer[9][9];

        // Row 1
        board[0][0] = 2;
        board[2][0] = 8;
        board[4][0] = 9;
        board[6][0] = 5;
        board[7][0] = 1;

        // Row 2
        board[1][1] = 7;

        // Row 3
        board[4][2] = 8;
        board[5][2] = 3;
        board[6][2] = 6;
        board[7][2] = 2;
        board[8][2] = 7;

        // Row 4
        board[0][3] = 8;
        board[3][3] = 2;
        board[6][3] = 7;

        // Row 5
        board[1][4] = 5;
        board[2][4] = 2;
        board[3][4] = 7;
        board[4][4] = 1;

        // Row 6
        board[0][5] = 4;
        board[2][5] = 7;
        board[4][5] = 3;
        board[7][5] = 5;

        // Row 7
        board[0][6] = 7;
        board[1][6] = 8;
        board[4][6] = 6;
        board[6][6] = 9;
        board[8][6] = 5;

        // Row 8
        board[1][7] = 2;
        board[4][7] = 7;
        board[5][7] = 5;
        board[6][7] = 8;
        board[7][7] = 6;
        board[8][7] = 3;

        // Row 9
        board[0][8] = 3;
        board[4][8] = 4;
        board[8][8] = 2;

        return new SudokuBoard("Easy Board 1", board);
    }

    public static SudokuBoard mediumBoard1() {
        Integer[][] board = new Integer[9][9];

        // Row 1
        board[1][0] = 5;
        board[4][0] = 9;
        board[6][0] = 8;
        board[8][0] = 6;

        // Row 2
        board[1][1] = 6;
        board[2][1] = 4;
        board[4][1] = 1;

        // Row 3
        board[0][2] = 2;
        board[1][2] = 9;
        board[4][2] = 7;
        board[5][2] = 6;

        // Row 4
        board[3][3] = 7;
        board[4][3] = 3;
        board[6][3] = 1;
        board[7][3] = 2;

        // Row 5
        board[1][4] = 1;
        board[5][4] = 5;
        board[7][4] = 4;
        board[8][4] = 9;

        // Row 6
        board[0][5] = 3;
        board[8][5] = 7;

        // Row 7
        board[0][6] = 4;
        board[6][6] = 5;
        board[8][6] = 1;

        // Row 8
        board[0][7] = 6;
        board[1][7] = 3;
        board[4][7] = 8;
        board[5][7] = 2;

        // Row 9
        board[3][8] = 4;

        return new SudokuBoard("Medium Board 1", board);
    }

    public static SudokuBoard hardBoard1() {
        Integer[][] board = new Integer[9][9];

        // Row 1
        board[1][0] = 5;
        board[4][0] = 3;

        // Row 2
        board[1][1] = 3;
        board[5][1] = 8;
        board[7][1] = 6;
        board[8][1] = 5;

        // Row 3
        board[0][2] = 7;
        board[2][2] = 8;
        board[4][2] = 6;

        // Row 4
        board[2][3] = 5;
        board[7][3] = 7;

        // Row 5
        board[1][4] = 2;
        board[6][4] = 6;
        board[7][4] = 1;

        // Row 6
        board[0][5] = 8;
        board[3][5] = 4;
        board[6][5] = 5;

        // Row 7
        board[0][6] = 5;
        board[1][6] = 6;
        board[4][6] = 4;
        board[5][6] = 3;
        board[8][6] = 2;

        // Row 8
        board[3][7] = 1;
        board[4][7] = 5;
        board[7][7] = 3;
        board[8][7] = 6; // added

        // Row 9
        board[2][8] = 2;
        board[4][8] = 8;
        board[6][8] = 9;

        return new SudokuBoard("Hard Board 1", board);
    }

    public static SudokuBoard expertBoard1() {
        SudokuBoard board = new SudokuBoard("Expert Board 1");

        /* 1st Row */
        board.setRow(1, Arrays.asList(0, 1, 6, /**/ 0, 0, 0, /**/ 0, 7, 0));
        board.setRow(2, Arrays.asList(8, 0, 0, /**/ 0, 0, 1, /**/ 0, 0, 0));
        board.setRow(3, Arrays.asList(0, 0, 0, /**/ 8, 0, 0, /**/ 0, 0, 0));
        /* 2nd Row */
        board.setRow(4, Arrays.asList(0, 0, 0, /**/ 2, 0, 8, /**/ 0, 0, 4));
        board.setRow(5, Arrays.asList(9, 0, 4, /**/ 5, 0, 7, /**/ 6, 0, 2));
        board.setRow(6, Arrays.asList(0, 6, 0, /**/ 0, 4, 0, /**/ 1, 0, 0));
        /* 3rd Row */
        board.setRow(7, Arrays.asList(0, 0, 2, /**/ 6, 0, 0, /**/ 9, 0, 0));
        board.setRow(8, Arrays.asList(1, 0, 0, /**/ 9, 0, 0, /**/ 0, 3, 0));
        board.setRow(9, Arrays.asList(0, 0, 0, /**/ 0, 0, 5, /**/ 0, 2, 0));

        validateBoard(board);

        return board;
    }

    private static void validateBoard(SudokuBoard board) {
        assert board.isValid() : "Board creation invalid for " + board.toString();
    }

    public static SudokuBoard expertBoard2() {
        SudokuBoard board = new SudokuBoard("Expert Board 2");

        /* 1st Row */
        board.setRow(1, Arrays.asList(0, 0, 0, /**/ 0, 0, 0, /**/ 5, 1, 0));
        board.setRow(2, Arrays.asList(5, 0, 9, /**/ 4, 0, 1, /**/ 0, 0, 0));
        board.setRow(3, Arrays.asList(0, 0, 0, /**/ 0, 6, 8, /**/ 0, 0, 4));
        /* 2nd Row */
        board.setRow(4, Arrays.asList(0, 8, 2, /**/ 0, 0, 7, /**/ 1, 0, 0));
        board.setRow(5, Arrays.asList(0, 0, 3, /**/ 2, 0, 0, /**/ 0, 0, 0));
        board.setRow(6, Arrays.asList(6, 0, 0, /**/ 0, 0, 0, /**/ 0, 0, 0));
        /* 3rd Row */
        board.setRow(7, Arrays.asList(0, 0, 0, /**/ 0, 0, 0, /**/ 0, 9, 0));
        board.setRow(8, Arrays.asList(0, 0, 0, /**/ 0, 5, 0, /**/ 6, 3, 7));
        board.setRow(9, Arrays.asList(0, 6, 0, /**/ 8, 0, 2, /**/ 0, 0, 0));

        validateBoard(board);

        return board;
    }

    public static SudokuBoard emptyBoard() {
        SudokuBoard board = new SudokuBoard("Empty Board");

        /* 1st Row */
        board.setRow(1, Arrays.asList(0, 0, 0, /**/ 0, 0, 0, /**/ 0, 0, 0));
        board.setRow(2, Arrays.asList(0, 0, 0, /**/ 0, 0, 0, /**/ 0, 0, 0));
        board.setRow(3, Arrays.asList(0, 0, 0, /**/ 0, 0, 0, /**/ 0, 0, 0));
        /* 2nd Row */
        board.setRow(4, Arrays.asList(0, 0, 0, /**/ 0, 0, 0, /**/ 0, 0, 0));
        board.setRow(5, Arrays.asList(0, 0, 0, /**/ 0, 0, 0, /**/ 0, 0, 0));
        board.setRow(6, Arrays.asList(0, 0, 0, /**/ 0, 0, 0, /**/ 0, 0, 0));
        /* 3rd Row */
        board.setRow(7, Arrays.asList(0, 0, 0, /**/ 0, 0, 0, /**/ 0, 0, 0));
        board.setRow(8, Arrays.asList(0, 0, 0, /**/ 0, 0, 0, /**/ 0, 0, 0));
        board.setRow(9, Arrays.asList(0, 0, 0, /**/ 0, 0, 0, /**/ 0, 0, 0));

        validateBoard(board);

        return board;
    }

    public static SudokuBoard puzzler1a() {
        SudokuBoard board = new SudokuBoard("Puzzler 1A");

        /* 1st Row */
        board.setRow(1, Arrays.asList(0, 3, 0, /**/ 0, 0, 9, /**/ 5, 0, 0));
        board.setRow(2, Arrays.asList(5, 0, 0, /**/ 0, 0, 2, /**/ 0, 0, 0));
        board.setRow(3, Arrays.asList(0, 0, 0, /**/ 0, 6, 0, /**/ 0, 0, 2));
        /* 2nd Row */
        board.setRow(4, Arrays.asList(0, 0, 6, /**/ 5, 0, 0, /**/ 0, 4, 3));
        board.setRow(5, Arrays.asList(9, 0, 0, /**/ 0, 0, 0, /**/ 7, 0, 0));
        board.setRow(6, Arrays.asList(0, 4, 1, /**/ 3, 0, 8, /**/ 0, 0, 0));
        /* 3rd Row */
        board.setRow(7, Arrays.asList(0, 2, 0, /**/ 6, 0, 1, /**/ 0, 0, 0));
        board.setRow(8, Arrays.asList(0, 0, 8, /**/ 9, 0, 0, /**/ 0, 0, 6));
        board.setRow(9, Arrays.asList(1, 0, 0, /**/ 0, 2, 0, /**/ 0, 7, 0));

        validateBoard(board);

        return board;
    }

    public static SudokuBoard puzzler1b() {
        SudokuBoard board = new SudokuBoard("Puzzler 1B");

        /* 1st Row */
        board.setRow(1, Arrays.asList(0, 0, 0, /**/ 0, 0, 0, /**/ 0, 0, 0));
        board.setRow(2, Arrays.asList(0, 0, 0, /**/ 3, 2, 6, /**/ 0, 0, 0));
        board.setRow(3, Arrays.asList(0, 0, 2, /**/ 9, 0, 1, /**/ 7, 0, 0));
        /* 2nd Row */
        board.setRow(4, Arrays.asList(1, 0, 8, /**/ 0, 0, 0, /**/ 5, 0, 6));
        board.setRow(5, Arrays.asList(4, 3, 0, /**/ 0, 0, 0, /**/ 0, 9, 2));
        board.setRow(6, Arrays.asList(0, 0, 5, /**/ 0, 0, 0, /**/ 8, 0, 0));
        /* 3rd Row */
        board.setRow(7, Arrays.asList(0, 0, 0, /**/ 0, 3, 0, /**/ 0, 0, 0));
        board.setRow(8, Arrays.asList(6, 0, 0, /**/ 5, 0, 7, /**/ 0, 0, 4));
        board.setRow(9, Arrays.asList(5, 7, 0, /**/ 6, 0, 4, /**/ 0, 8, 9));

        validateBoard(board);

        return board;
    }

    public static SudokuBoard puzzler1c() {
        SudokuBoard board = new SudokuBoard("Puzzler 1C");

        /* 1st Row */
        board.setRow(1, Arrays.asList(0, 0, 0, /**/ 0, 0, 7, /**/ 0, 0, 2));
        board.setRow(2, Arrays.asList(9, 0, 0, /**/ 0, 3, 4, /**/ 0, 0, 8));
        board.setRow(3, Arrays.asList(4, 0, 0, /**/ 0, 1, 0, /**/ 0, 7, 0));
        /* 2nd Row */
        board.setRow(4, Arrays.asList(0, 5, 0, /**/ 0, 0, 0, /**/ 8, 0, 0));
        board.setRow(5, Arrays.asList(0, 0, 1, /**/ 0, 9, 6, /**/ 0, 0, 4));
        board.setRow(6, Arrays.asList(0, 9, 0, /**/ 0, 0, 0, /**/ 2, 0, 0));
        /* 3rd Row */
        board.setRow(7, Arrays.asList(3, 0, 0, /**/ 0, 6, 0, /**/ 0, 1, 0));
        board.setRow(8, Arrays.asList(1, 0, 0, /**/ 0, 2, 5, /**/ 0, 0, 9));
        board.setRow(9, Arrays.asList(0, 0, 0, /**/ 0, 0, 8, /**/ 0, 0, 7));

        validateBoard(board);

        return board;
    }
}
