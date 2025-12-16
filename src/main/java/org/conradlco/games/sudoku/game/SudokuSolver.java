package org.conradlco.games.sudoku.game;

import lombok.extern.log4j.Log4j2;

import java.awt.Point;
import java.util.*;
import java.util.stream.Collectors;

@Log4j2
public class SudokuSolver {

  private SudokuSolver() {}

  public static SudokuBoard findMissingDigitsByXYZ(SudokuBoard oldBoard) {
    SudokuBoard board = new SudokuBoard(oldBoard);
    List<Pair<Point, Integer>> possibleSquares = board.possibleSquares();

    log.info("---- New Evaluation ----");
    for (int y = 0; y < 9; y++) {
      for (int x = 0; x < 9; x++) {
        if (board.get(x, y) == null) {
          Point p = new Point(x, y);
          List<Integer> optionsForSquare =
              possibleSquares.stream()
                  .filter(kvp -> kvp.getKey().equals(p))
                  .map(Pair::getValue)
                  .toList();
          if (optionsForSquare.size() == 1) {
            board.set(x, y, optionsForSquare.get(0));
          }
        }
      }
    }

    return board;
  }

  public static SudokuBoard findMissingZDigitsByElimination(SudokuBoard oldBoard) {
    SudokuBoard board = new SudokuBoard(oldBoard);

    for (int y = 0; y < 3; y++) {
      for (int x = 0; x < 3; x++) {
        List<Point> emptySquares = new ArrayList<>();
        List<Integer> remainingNumbers = createListOfAllNumbers();

        for (int py = y * 3; py < (y + 1) * 3; py++) {
          for (int px = x * 3; px < (x + 1) * 3; px++) {
            if (board.get(px, py) == null) {
              emptySquares.add(new Point(px, py));
            } else {
              remainingNumbers.remove(board.get(px, py));
            }
          }
        }

        for (Integer n : remainingNumbers) {
          // New list for each missing number for each empty square
          List<Point> emptySquaresTemp = new ArrayList<>();
          emptySquaresTemp.addAll(emptySquares);

          // Logic to remove if on same X/Y row
          for (int zy = 0; zy < 9; zy++) {
            for (int zx = 0; zx < 9; zx++) {
              if (n.equals(board.get(zx, zy))) {
                final int fzx = zx;
                final int fzy = zy;
                emptySquaresTemp.removeIf(p -> p.x == fzx);
                emptySquaresTemp.removeIf(p -> p.y == fzy);
              }
            }
          }

          // Check if single solution for empty square
          if (emptySquaresTemp.size() == 1) {
            Point p = emptySquaresTemp.get(0);
            log.info("Second algorithm found {} = {}", p, n);
            board.set(p.x, p.y, n);
          } else {
            log.info("Empty square count {}", emptySquaresTemp.size());
          }
        }
      }
    }

    return board;
  }

  public static final Integer getPointX(Pair<Point, Integer> pair) {
    return pair.getKey().x;
  }

  public static final Integer getPointY(Pair<Point, Integer> pair) {
    return pair.getKey().y;
  }

  public static final Integer getPointZ(Pair<Point, Integer> pair) {
    return SudokuBoard.subSquareIndex(pair.getKey());
  }

  public static SudokuBoard findDigitByAllCombinationsInvalid(
      SudokuBoard oldBoard, boolean lookForward) {
    if (oldBoard == null) {
      throw new IllegalArgumentException("Board passed in not empty");
    }

    log.info("---- FINAL CALCULATION METHOD ----");

    SudokuBoard board = new SudokuBoard(oldBoard);
    List<Pair<Point, Integer>> possibleSquares = board.possibleSquares(lookForward ? 1 : 0);

    for (int x = 1; x < 10; x++) {
      final int i = x;
      List<Pair<Point, Integer>> possibleSquaresByValue =
          possibleSquares.stream().filter(kvp -> kvp.getValue().equals(i)).toList();

      log.info("Iteration {} has {} options", i, possibleSquaresByValue.size());

      // By X
      List<Pair<Point, Integer>> onlyXAxis =
          possibleSquaresByValue.stream()
              .collect(Collectors.groupingBy(SudokuSolver::getPointX))
              .values()
              .stream()
              .filter(l -> l.size() == 1)
              .map(l -> l.get(0))
              .toList();

      if (!onlyXAxis.isEmpty()) {
        log.info("X Axis has {} possibilities", onlyXAxis.size());
        Pair<Point, Integer> match = onlyXAxis.get(0);
        log.info("Solution chosen: {}", match);
        board.set(match.getKey().x, match.getKey().y, match.getValue());

        return board;
      } else {
        log.info("No X Axis matches");
      }

      // By Y
      List<Pair<Point, Integer>> onlyYAxis =
          possibleSquaresByValue.stream()
              .collect(Collectors.groupingBy(SudokuSolver::getPointY))
              .values()
              .stream()
              .filter(l -> l.size() == 1)
              .map(l -> l.get(0))
              .toList();

      if (!onlyYAxis.isEmpty()) {
        log.info("Y Axis has {} possibilities", onlyYAxis.size());
        Pair<Point, Integer> match = onlyYAxis.get(0);
        log.info("Solution chosen: {}", match);
        board.set(match.getKey().x, match.getKey().y, match.getValue());

        return board;
      } else {
        log.info("No Y Axis matches");
      }

      // By Z
      List<Pair<Point, Integer>> onlyZAxis =
          possibleSquaresByValue.stream()
              .collect(Collectors.groupingBy(SudokuSolver::getPointZ))
              .values()
              .stream()
              .filter(l -> l.size() == 1)
              .map(l -> l.get(0))
              .toList();

      if (!onlyZAxis.isEmpty()) {
        log.info("Z Axis has {} possibilities", onlyZAxis.size());
        Pair<Point, Integer> match = onlyZAxis.get(0);
        log.info("Solution chosen: {}", match);
        board.set(match.getKey().x, match.getKey().y, match.getValue());

        return board;
      } else {
        log.info("No Z Axis matches");
      }
    }

    return board;
  }

  public static SudokuBoard iterate(SudokuBoard board) {
    if (board.isComplete()) {
      log.info("Board solved");
      return board;
    }

    SudokuBoard firstAttempt = findMissingDigitsByXYZ(board);

    // Basic XYZ search found a result
    if (!firstAttempt.equals(board)) {
      log.info("Progress made with algorithm 1");
      return firstAttempt;
    }

    // Go to more complex solution
    SudokuBoard secondAttempt = findMissingZDigitsByElimination(board);

    if (!secondAttempt.equals(board)) {
      log.info("Progress made with algorithm 2");
      return secondAttempt;
    }

    SudokuBoard thirdAttempt = findDigitByAllCombinationsInvalid(board, false);

    if (!thirdAttempt.equals(board)) {
      log.info("Progress made with algorithm 3");
      return thirdAttempt;
    } else {
      log.warn("NO PROGRESS MADE - SOLVER IS STUCK :(");
    }

    SudokuBoard fourthAttempt = findDigitByAllCombinationsInvalid(board, true);

    if (!fourthAttempt.equals(board)) {
      log.info("Progress made with algorithm 4");
    } else {
      log.warn("NO PROGRESS MADE - SOLVER IS STUCK :(");
    }

    return fourthAttempt;
  }

  private static List<Integer> createListOfAllNumbers() {
    List<Integer> allNumbers = new ArrayList<>();

    allNumbers.add(1);
    allNumbers.add(2);
    allNumbers.add(3);
    allNumbers.add(4);
    allNumbers.add(5);
    allNumbers.add(6);
    allNumbers.add(7);
    allNumbers.add(8);
    allNumbers.add(9);

    return allNumbers;
  }
}
