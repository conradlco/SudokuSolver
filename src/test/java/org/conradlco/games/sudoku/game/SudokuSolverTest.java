package org.conradlco.games.sudoku.game;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.*;

import org.junit.jupiter.api.*;

class SudokuSolverTest {

  @Nested
  class IsValidTest {
    @Test
    void should_BeInvalidBoard_When_ContainsInvalid10() {
      // given
      Integer[][] boardArray = new Integer[9][9];

      boardArray[0][0] = 10;

      SudokuBoard board = new SudokuBoard(boardArray);

      // when
      boolean actual = board.isValid();

      // then
      assertEquals(false, actual);
    }

    @Test
    void should_BeInvalidBoard_When_ContainsInvalid0() {
      // given
      Integer[][] boardArray = new Integer[9][9];

      boardArray[8][0] = 0;

      SudokuBoard board = new SudokuBoard(boardArray);

      // when
      boolean actual = board.isValid();

      // then
      assertEquals(false, actual);
    }

    @Test
    void should_BeValidBoard_When_XYFilledInversely() {
      // given
      Integer[][] boardArray = new Integer[9][9];

      for (int a = 0; a < 9; a++) {
        if (a > 0) {
          boardArray[0][a] = 10 - a;
        }
        boardArray[a][0] = a + 1;
      }

      SudokuBoard board = new SudokuBoard(boardArray);

      // when
      boolean actual = board.isValid();

      // then
      assertEquals(true, actual);
    }

    @Test
    void should_NotBeValidBoard_When_XYFilledSame() {
      // given
      Integer[][] boardArray = new Integer[9][9];

      for (int a = 0; a < 9; a++) {
        boardArray[0][a] = a + 1;
        boardArray[a][0] = a + 1;
      }

      SudokuBoard board = new SudokuBoard(boardArray);

      // when
      boolean actual = board.isValid();

      // then
      assertEquals(false, actual);
    }

    @Test
    void should_NotBeValidBoard_When_YHasDuplicateDigit() {
      // given
      Integer[][] boardArray = new Integer[9][9];

      for (int a = 0; a < 9; a++) {
        boardArray[0][a] = a + 1;
      }
      boardArray[0][0] = 9;

      SudokuBoard board = new SudokuBoard(boardArray);

      // when
      boolean actual = board.isValid();

      // then
      assertEquals(false, actual);
    }

    @Test
    void should_NotBeValidBoard_When_XHasDuplicateDigit() {
      // given
      Integer[][] boardArray = new Integer[9][9];

      for (int a = 0; a < 9; a++) {
        boardArray[a][0] = a + 1;
      }
      boardArray[0][0] = 9;

      SudokuBoard board = new SudokuBoard(boardArray);

      // when
      boolean actual = board.isValid();

      // then
      assertEquals(false, actual);
    }

    @Test
    void should_NotBeValidBoard_When_ZHasDuplicateDigit() {
      // given
      Integer[][] boardArray = new Integer[9][9];

      boardArray[1][0] = 2;
      boardArray[2][0] = 3;
      boardArray[0][1] = 4;
      boardArray[1][1] = 3; // Duplicate
      boardArray[2][1] = 6;
      boardArray[0][2] = 7;
      boardArray[1][2] = 8;
      boardArray[2][2] = 9;

      SudokuBoard board = new SudokuBoard(boardArray);

      // when
      boolean actual = board.isValid();

      // then
      assertEquals(false, actual);
    }
  }

  @Nested
  class SubSquareMatch {
    @Test
    void should_MatchSubSquare_When_InSame3By3_Square() {
      // when
      Point p = new Point(0, 0);
      Pair<Point, Integer> kvp = new Pair<>(p, 3);

      // then
      assertTrue(SudokuBoard.subSquareMatch(kvp, 2, 2));
    }

    @Test
    void should_MatchSubSquare_When_InSame3By3_Exact() {
      // when
      Point p = new Point(1, 1);
      Pair<Point, Integer> kvp = new Pair<>(p, 3);

      // then
      assertTrue(SudokuBoard.subSquareMatch(kvp, 1, 1));
    }

    @Test
    void shouldNot_MatchSubSquare_When_InSame3By3() {
      // when
      Point p = new Point(0, 0);
      Pair<Point, Integer> kvp = new Pair<>(p, 3);

      // then
      assertFalse(SudokuBoard.subSquareMatch(kvp, 8, 8));
    }

    @Test
    void shouldNot_MatchSubSquare_When_InSame3By3Opp() {
      // when
      Point p = new Point(8, 5);
      Pair<Point, Integer> kvp = new Pair<>(p, 3);

      // then
      assertFalse(SudokuBoard.subSquareMatch(kvp, 0, 0));
    }
  }

  @Nested
  class FindMissingDigitsByXYZ {
    @Test
    void should_FindLastNumber_When_XYAxisFilled1() {
      // given
      Integer[][] board = new Integer[9][9];

      for (int a = 1; a < 9; a++) {
        board[0][a] = 10 - a;
        board[a][0] = a + 1;
      }

      SudokuBoard beforeCalc = new SudokuBoard(board);
      assertEquals(true, beforeCalc.isValid());

      SudokuBoard expected = new SudokuBoard(beforeCalc);
      expected.set(0, 0, 1);
      assertEquals(true, expected.isValid());

      // when
      SudokuBoard actual = SudokuSolver.findMissingDigitsByXYZ(beforeCalc);

      // then
      assertArrayEquals(expected.getArray(), actual.getArray());
    }

    @Test
    void should_FindLastNumber_When_XYAxisFilled() {
      // given
      Integer[][] board = new Integer[9][9];

      for (int a = 1; a < 9; a++) {
        board[0][a] = 10 - a;
        board[a][0] = a + 1;
      }
      board[1][0] = null;
      board[0][2] = null;

      SudokuBoard beforeCalc = new SudokuBoard(board);
      assertEquals(true, beforeCalc.isValid());

      SudokuBoard expected = new SudokuBoard(beforeCalc);
      expected.set(0, 0, 1);
      assertEquals(true, expected.isValid());

      // when
      SudokuBoard actual = SudokuSolver.findMissingDigitsByXYZ(beforeCalc);

      // then
      assertEquals(true, actual.isValid());
      assertArrayEquals(expected.getArray(), actual.getArray());
    }

    @Test
    void should_FindLastNumber_When_XYAxisFilled3() {
      // given
      Integer[][] board = new Integer[9][9];

      for (int a = 1; a < 9; a++) {
        board[0][a] = 10 - a;
        board[a][0] = a + 1;
      }
      board[1][0] = null;
      board[0][2] = null;

      SudokuBoard beforeCalc = new SudokuBoard(board);
      assertEquals(true, beforeCalc.isValid());

      SudokuBoard expected = new SudokuBoard(beforeCalc);
      expected.set(0, 0, 1);
      assertEquals(true, expected.isValid());

      // when
      SudokuBoard actual = SudokuSolver.findMissingDigitsByXYZ(beforeCalc);

      // then
      assertEquals(true, actual.isValid());
      assertArrayEquals(expected.getArray(), actual.getArray());
    }

    @Test
    void should_FindLastNumber_When_SubSquareFilled() {
      // given
      Integer[][] board = new Integer[9][9];

      board[1][0] = 2;
      board[2][0] = 3;
      board[0][1] = 4;
      board[1][1] = 5;
      board[2][1] = 6;
      board[0][2] = 7;
      board[1][2] = 8;
      board[2][2] = 9;

      SudokuBoard beforeCalc = new SudokuBoard(board);
      assertEquals(true, beforeCalc.isValid());

      SudokuBoard expected = new SudokuBoard(beforeCalc);
      expected.set(0, 0, 1);

      // when
      SudokuBoard actual = SudokuSolver.findMissingDigitsByXYZ(beforeCalc);

      // then
      assertEquals(true, actual.isValid());
      assertArrayEquals(expected.getArray(), actual.getArray());
    }

    @Test
    void should_NotSolve_When_OnlyPartialSubSquare() {
      // given
      Integer[][] board = new Integer[9][9];

      board[1][0] = 2;
      board[2][0] = 3;
      board[0][1] = 4;
      board[1][1] = 5;
      board[2][1] = 6;
      board[0][2] = 7;
      board[1][2] = 8;

      SudokuBoard expected = new SudokuBoard(board);
      assertEquals(true, expected.isValid());

      // when
      SudokuBoard actual = SudokuSolver.findMissingDigitsByXYZ(expected);

      // then
      assertArrayEquals(expected.getArray(), actual.getArray());
    }
  }

  @Nested
  class FindMissingZDigitsByElimination {

    @Test
    void should_FindMissingDigit_When_ZMissingOnly1ValidDigit() {
      // given
      Integer[][] board = new Integer[9][9];

      board[2][0] = 3;
      board[0][1] = 4;
      board[1][1] = 5;
      board[2][1] = 6;
      board[0][2] = 7;
      board[1][2] = 8;
      board[2][2] = 9;

      board[0][4] = 2;

      SudokuBoard beforeCalc = new SudokuBoard(board);
      assertEquals(true, beforeCalc.isValid());

      SudokuBoard expected = new SudokuBoard(beforeCalc);
      expected.set(1, 0, 2);
      assertEquals(true, expected.isValid());

      // when
      SudokuBoard actual = SudokuSolver.findMissingZDigitsByElimination(beforeCalc);

      // then
      assertArrayEquals(expected.getArray(), actual.getArray());
    }
  }

  @Nested
  class FindMissingXYDigitsByElimination {

    @Test
    void should_FindMissingDigit_When_XYMissingOnly1ValidDigit() {
      // given
      Integer[][] board = new Integer[9][9];

      board[5][1] = 1;
      board[7][2] = 1;
      board[6][3] = 1;
      board[1][4] = 1;
      board[3][5] = 1;
      board[8][6] = 1;
      board[2][7] = 1;
      board[4][8] = 1;

      SudokuBoard beforeCalc = new SudokuBoard(board);
      assertEquals(true, beforeCalc.isValid());

      SudokuBoard expected = new SudokuBoard(beforeCalc);
      expected.set(0, 0, 1);
      assertEquals(true, expected.isValid());

      // when
      SudokuBoard actual = SudokuSolver.findMissingZDigitsByElimination(beforeCalc);

      // then
      assertArrayEquals(expected.getArray(), actual.getArray());
    }
  }

  @Nested
  class FindDigitByAllCombinationsInvalid {
    @Test
    void should_FindDigit_When_AllOtherCombinationsInvalid() {
      // given
      Integer[][] board = new Integer[9][9];

      // Top right box where 7 can be placed
      board[7][1] = 6;
      board[8][1] = 5;

      // Other 7s
      board[0][2] = 7;
      board[7][3] = 7;

      // Box with just 6 and 7 left
      board[3][6] = 9;
      board[4][6] = 4;
      board[5][6] = 3;
      board[3][7] = 1;
      board[4][7] = 5;
      board[5][7] = 2;
      board[4][8] = 8;

      // Box bottom-right that can only have 7 on left side
      board[7][6] = 8;
      board[8][6] = 2;
      board[7][7] = 3;
      board[8][7] = 6;
      board[6][8] = 9;
      board[7][8] = 5;

      SudokuBoard beforeCalc = new SudokuBoard(board);
      assertEquals(true, beforeCalc.isValid());

      SudokuBoard expected = new SudokuBoard(beforeCalc);
      expected.set(8, 0, 7);
      assertEquals(true, expected.isValid());

      // when
      SudokuBoard actual = SudokuSolver.findDigitByAllCombinationsInvalid(beforeCalc, true);

      // then
      assertArrayEquals(expected.getArray(), actual.getArray());
    }
  }
}
