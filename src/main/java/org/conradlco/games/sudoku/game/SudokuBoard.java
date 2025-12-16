package org.conradlco.games.sudoku.game;

import lombok.extern.log4j.Log4j2;

import java.awt.Point;
import java.util.*;
import java.util.stream.Collectors;

@Log4j2
public class SudokuBoard {

  private static final int RECURSION_LEVEL = 1;

  private Integer[][] board;
  private SudokuBoard oldBoard;

  private String name;

  public SudokuBoard() {
    board = new Integer[9][9];
  }

  public SudokuBoard(String name) {
    this.name = name;
    board = new Integer[9][9];
  }

  public SudokuBoard(Integer[][] board) {
    this.board = board;
  }

  public SudokuBoard(Integer[][] board, SudokuBoard oldBoard) {
    this.board = board;
    this.oldBoard = oldBoard;
    this.name = oldBoard.name;
  }

  public SudokuBoard(SudokuBoard toCopy) {
    this.oldBoard = toCopy;
    this.name = toCopy.name;

    this.board = new Integer[9][9];
    for (int x = 0; x < 9; x++) {
      for (int y = 0; y < 9; y++) {
        this.board[x][y] = toCopy.get(x, y);
      }
    }
  }

  public SudokuBoard(String name, Integer[][] board) {
    this.name = name;
    this.board = board;
  }

  public Integer get(int x, int y) {
    return board[x][y];
  }

  public boolean isNew(int x, int y) {
    if (oldBoard != null) {
      if (oldBoard.get(x, y) == null && board[x][y] != null) {
        return true;
      }
    } else {
      return true;
    }

    return false;
  }

  public void set(Pair<Point, Integer> kvp) {
    set(kvp.getKey().x, kvp.getKey().y, kvp.getValue());
  }

  public void set(int x, int y, Integer i) {
    if (board[x][y] != null) {
      throw new IllegalArgumentException("Square (" + x + ", " + y + ") must be empty");
    }
    board[x][y] = i;
    if (!isValid()) {
      throw new IllegalArgumentException(
          "Board invalid after setter for (" + x + ", " + y + ") = " + i);
    }
  }

  public void setRow(int row, List<Integer> rowList) {
    if (row <= 0 && row > 9) {
      throw new IllegalArgumentException("Rows must be between 1-9: " + row);
    }

    if (rowList.size() != 9) {
      throw new IllegalArgumentException("Must have 9 rows but had " + rowList.size());
    }

    for (int x = 0; x < 9; x++) {
      board[x][row - 1] = rowList.get(x) != null && rowList.get(x) != 0 ? rowList.get(x) : null;
    }
  }

  public Integer[][] getArray() {
    return board;
  }

  public boolean isComplete() {
    for (int y = 0; y < 9; y++) {
      for (int x = 0; x < 9; x++) {
        if (board[x][y] == null) {
          return false;
        }
      }
    }

    return true;
  }

  public boolean isValid() {
    List<Integer> digits = new ArrayList<>();

    // Check Only 1-9 digits
    for (int y = 0; y < 9; y++) {
      for (int x = 0; x < 9; x++) {
        if (board[x][y] != null && (board[x][y] < 1 || board[x][y] > 9)) {
          return false;
        }
      }
    }

    // Check X Axis'
    for (int y = 0; y < 9; y++) {
      for (int x = 0; x < 9; x++) {
        if (board[x][y] != null) {
          if (digits.contains(board[x][y])) {
            return false;
          } else {
            digits.add(board[x][y]);
          }
        }
      }
      digits.clear();
    }

    // Check Y Axis'
    for (int x = 0; x < 9; x++) {
      for (int y = 0; y < 9; y++) {
        if (board[x][y] != null) {
          if (digits.contains(board[x][y])) {
            return false;
          } else {
            digits.add(board[x][y]);
          }
        }
      }
      digits.clear();
    }

    // Check Z Axis' (sub squares)
    for (int y = 0; y < 3; y++) {
      for (int x = 0; x < 3; x++) {
        for (int py = y * 3; py < (y + 1) * 3; py++) {
          for (int px = x * 3; px < (x + 1) * 3; px++) {
            if (board[px][py] != null) {
              if (digits.contains(board[px][py])) {
                return false;
              } else {
                digits.add(board[px][py]);
              }
            }
          }
        }
        digits.clear();
      }
    }

    return true;
  }

  public List<Integer> optionsForSquare(int x, int y) {
    if (get(x, y) == null) {
      List<Pair<Point, Integer>> possibleSquares = possibleSquares();

      return possibleSquares.stream()
          .filter(p -> p.getKey().getX() == x && p.getKey().getY() == y)
          .map(Pair::getValue)
          .toList();
    }

    return Collections.emptyList();
  }

  public List<Pair<Point, Integer>> possibleSquares() {
    return possibleSquares(0);
  }

  public List<Pair<Point, Integer>> possibleSquares(int lookAheadCount) {
    List<Pair<Point, Integer>> possibleSquares = new ArrayList<>();

    for (int x = 0; x < 9; x++) {
      for (int y = 0; y < 9; y++) {
        if (get(x, y) != null) {
          possibleSquares.add(new Pair<>(new Point(x, y), get(x, y)));
        } else {
          for (int z = 1; z < 10; z++) {
            possibleSquares.add(new Pair<>(new Point(x, y), z));
          }
        }
      }
    }

    for (int x = 0; x < 9; x++) {
      for (int y = 0; y < 9; y++) {
        if (get(x, y) != null) {
          final int fy = y;
          final int fx = x;

          possibleSquares.removeIf(
              p ->
                  p.getKey().getX() != fx
                      && p.getKey().getY() == fy
                      && p.getValue().equals(get(fx, fy)));
          possibleSquares.removeIf(
              p ->
                  p.getKey().getY() != fy
                      && p.getKey().getX() == fx
                      && p.getValue().equals(get(fx, fy)));
          possibleSquares.removeIf(
              p ->
                  (fx != p.getKey().x || fy != p.getKey().y)
                      && p.getValue().equals(get(fx, fy))
                      && subSquareMatch(p, fx, fy));
        }
      }
    }

    possibleSquares = recursiveElimination(possibleSquares, RECURSION_LEVEL);

    possibleSquares = clearExistingSquares(possibleSquares);

    if (lookAheadCount > 0) {
      return lookForward(possibleSquares, lookAheadCount - 1);
    }

    return possibleSquares;
  }

  public List<Pair<Point, Integer>> lookForward(
      List<Pair<Point, Integer>> possibleSquares, int lookAheadCount) {
    List<Pair<Point, Integer>> listToRemove = new ArrayList<>();
    for (Pair<Point, Integer> kvp : possibleSquares) {
      SudokuBoard hypotheticalBoard = new SudokuBoard(this);
      hypotheticalBoard.set(kvp);
      List<Pair<Point, Integer>> lookAheadSquares =
          hypotheticalBoard.possibleSquares(lookAheadCount);

      for (int x = 0; x < 9; x++) {
        for (int y = 0; y < 9; y++) {
          Point p = new Point(x, y);
          Optional<Pair<Point, Integer>> foundPossible =
              lookAheadSquares.stream().filter(k -> k.getKey().equals(p)).findFirst();
          if (hypotheticalBoard.get(x, y) == null && foundPossible.isEmpty()) {
            log.info("Removing impossible option: {}", kvp);
            listToRemove.add(kvp);
          }
        }
      }
    }

    return possibleSquares.stream().filter(i -> !listToRemove.contains(i)).toList();
  }

  private List<Pair<Point, Integer>> clearExistingSquares(
      List<Pair<Point, Integer>> possibleSquares) {
    return possibleSquares.stream()
        .filter(kvp -> board[kvp.getKey().x][kvp.getKey().y] == null)
        .toList();
  }

  public List<Pair<Point, Integer>> recursiveElimination(
      List<Pair<Point, Integer>> possibleSquares, int recursion) {
    if (recursion < 1) {
      return possibleSquares;
    }

    if (recursion > 5) {
      throw new IllegalArgumentException("Invalid recursion level: " + recursion);
    }

    final List<Pair<Point, Integer>> possibleSquaresCopy = new ArrayList<>(possibleSquares);

    List<Pair<Point, Integer>> result =
        possibleSquares.stream()
            .filter(kvp -> !mustBeInOtherSubSquare(kvp, possibleSquaresCopy))
            .toList();

    result = filterSameCombinations(result);

    if (result.size() < possibleSquares.size()) {
      return recursiveElimination(result, recursion - 1);
    } else {
      return result;
    }
  }

  private static List<Pair<Point, Integer>> filterByX(
      List<Pair<Point, Integer>> kvpList, Integer x) {
    return kvpList.stream().filter(kvp -> kvp.getKey().x == x).toList();
  }

  private static String listString(List<Pair<Point, Integer>> list) {
    return list.stream()
        .map(Pair::getValue)
        .sorted(Comparator.naturalOrder())
        .map(String::valueOf)
        .collect(Collectors.joining());
  }

  public List<Pair<Point, Integer>> filterSameCombinations(List<Pair<Point, Integer>> result) {
    List<Pair<Point, Integer>> itemsToRemove = new ArrayList<>();

    for (int x = 0; x < 9; x++) {
      List<Pair<Point, Integer>> onXAxis = filterByX(result, x);
      Map<Point, List<Pair<Point, Integer>>> bySquare =
          onXAxis.stream().collect(Collectors.groupingBy(Pair::getKey));
      List<String> occurrencesBySquare =
          bySquare.values().stream()
              .collect(Collectors.groupingBy(SudokuBoard::listString, Collectors.counting()))
              .entrySet()
              .stream()
              .filter(me -> me.getValue() >= me.getKey().length() && me.getKey().length() > 1)
              .map(Map.Entry::getKey)
              .toList();

      for (String s : occurrencesBySquare) {
        bySquare
            .keySet()
            .forEach(
                key -> {
                  String currentOccurrences = listString(bySquare.get(key));
                  if (!currentOccurrences.equals(s)) {
                    for (char c : s.toCharArray()) {
                      if (currentOccurrences.contains("" + c)) {
                        itemsToRemove.add(new Pair<>(key, Integer.parseInt("" + c)));
                      }
                    }
                  }
                });
      }
    }

    return result.stream().filter(i -> !itemsToRemove.contains(i)).toList();
  }

  private static boolean mustBeInOtherSubSquare(
      Pair<Point, Integer> kvp, List<Pair<Point, Integer>> possibleSquares) {
    final Point p = kvp.getKey();

    List<Point> possibleList =
        possibleSquares.stream()
            .filter(v -> v.getValue().equals(kvp.getValue()))
            .map(Pair::getKey)
            .filter(v -> !subSquareIndex(p).equals(subSquareIndex(v)))
            .toList();

    for (Point cp : possibleList) {
      List<Point> pointsInSquareDifferentAxis =
          possibleList.stream()
              .filter(v -> subSquareIndex(v).equals(subSquareIndex(cp)))
              .collect(Collectors.toList());

      pointsInSquareDifferentAxis.add(p);
      if (onSameAxis(pointsInSquareDifferentAxis)) {
        return true;
      }
    }

    return false;
  }

  public static boolean onSameAxis(List<Point> pointsOnAxis) {
    if (pointsOnAxis == null || pointsOnAxis.isEmpty()) {
      return false;
    }

    int lastX = pointsOnAxis.get(0).x;
    int lastY = pointsOnAxis.get(0).y;
    boolean xAligned = true;
    boolean yAligned = true;

    for (Point p : pointsOnAxis) {
      if (xAligned && p.x != lastX) {
        xAligned = false;
      }
      if (yAligned && p.y != lastY) {
        yAligned = false;
      }
      lastX = p.x;
      lastY = p.y;
    }

    return xAligned || yAligned;
  }

  public static Integer subSquareIndex(Point p) {
    return subSquareIndex(p.x, p.y);
  }

  public static int subSquareIndex(int x, int y) {
    return (y / 3) * 3 + (x / 3);
  }

  public static boolean subSquareMatch(Pair<Point, Integer> p, int x, int y) {
    return subSquareIndex(p.getKey().x, p.getKey().y) == subSquareIndex(x, y);
  }

  @Override
  public String toString() {
    return this.name;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null) return false;
    if (getClass() != obj.getClass()) return false;
    SudokuBoard other = (SudokuBoard) obj;
    return Arrays.deepEquals(board, other.board);
  }

  @Override
  public int hashCode() {
    int result = Objects.hash(name);
    result = 31 * result + Arrays.hashCode(board);
    return result;
  }
}
