package org.conradlco.games.sudoku;

import javax.swing.SwingUtilities;
import org.conradlco.games.sudoku.ui.SudokuSolverForm;

public class Main {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          SudokuSolverForm form = new SudokuSolverForm();
          form.setVisible(true);
        });
  }
}
