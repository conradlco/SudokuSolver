package org.conradlco.games.sudoku.ui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import lombok.extern.log4j.Log4j2;
import org.conradlco.games.sudoku.game.*;

@Log4j2
public class SudokuSolverForm extends JFrame implements MouseListener, ActionListener, KeyListener {

  private static final long serialVersionUID = 1L;
  public static final String WARNING_TITLE = "Warning";

  private transient SudokuBoard board;

  private JComboBox<SudokuBoard> examplesBox;
  private JTextField insertValueField;

  private Point selectedSquare;

  public SudokuSolverForm() {
    super("Sudoku Solver");

    board = SudokuLibrary.puzzler1c();

    this.addWindowListener(
        new WindowAdapter() {
          @Override
          public void windowClosing(WindowEvent e) {
            System.exit(0);
          }
        });

    setBounds(400, 100, 600, 600);

    this.addMouseListener(this);

    Container mainPanel = this.getContentPane();
    mainPanel.setLayout(new BorderLayout());
    mainPanel.add(new SudokuBoardPanel(), BorderLayout.CENTER);

    examplesBox = new JComboBox<>(SudokuLibrary.allExamples().toArray(new SudokuBoard[0]));
    examplesBox.addActionListener(this);
    mainPanel.add(examplesBox, BorderLayout.NORTH);

    insertValueField = new JTextField();
    insertValueField.addKeyListener(this);
    mainPanel.add(insertValueField, BorderLayout.SOUTH);
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == examplesBox) {
      board = (SudokuBoard) examplesBox.getSelectedItem();
      repaint();
    }
  }

  @Override
  public void keyTyped(KeyEvent e) {
    if (e.getSource() == insertValueField && e.getKeyChar() == KeyEvent.VK_ENTER) {
      if (insertValueField.getText().length() >= 3) {
        String field = insertValueField.getText();
        if (field.matches("[1-9]{3}")) {
          int x = Integer.parseInt(field.substring(0, 1));
          int y = Integer.parseInt(field.substring(1, 2));
          int val = Integer.parseInt(field.substring(2, 3));
          Point p = new Point(x - 1, y - 1);
          if (board.get(p.x, p.y) == null) {
            SudokuBoard newBoard = new SudokuBoard(board);
            try {
              newBoard.set(p.x, p.y, val);
              if (board.isValid()) {
                board = newBoard;
                repaint();
              }
            } catch (IllegalArgumentException iae) {
              JOptionPane.showMessageDialog(
                  this, "Resulting board is invalid", WARNING_TITLE, JOptionPane.WARNING_MESSAGE);
            }
          } else {
            JOptionPane.showMessageDialog(
                this, "Field not empty", WARNING_TITLE, JOptionPane.WARNING_MESSAGE);
          }

        } else {
          JOptionPane.showMessageDialog(
              this, "Set field should be 3 digits 1-9", WARNING_TITLE, JOptionPane.WARNING_MESSAGE);
        }
        insertValueField.setText("");
      }
    }
  }

  @Override
  public void keyPressed(KeyEvent e) {
    // Only KeyTyped required
  }

  @Override
  public void keyReleased(KeyEvent e) {
    // Only KeyTyped required
  }

  private class SudokuBoardPanel extends JPanel {
    private static final int BOARD_X = 100;
    private static final int BOARD_Y = 100;
    private static final int SQUARE_SIZE = 40;

    @Override
    public void paint(Graphics g) {
      g.setColor(Color.WHITE);
      g.fillRect(BOARD_X, BOARD_Y, SQUARE_SIZE * 9, SQUARE_SIZE * 9);

      for (int x = 0; x < 9; x++) {
        for (int y = 0; y < 9; y++) {
          g.setColor(Color.BLACK);
          g.drawRect(
              BOARD_X + x * SQUARE_SIZE, BOARD_Y + y * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
          if (selectedSquare != null && selectedSquare.x == x && selectedSquare.y == y) {
            g.setColor(Color.RED);
            g.drawOval(
                BOARD_X + x * SQUARE_SIZE, BOARD_Y + y * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
          }
        }
      }

      g.setColor(Color.BLACK);
      Graphics2D g2 = (Graphics2D) g;
      g2.setStroke(new BasicStroke(3));
      for (int x = 0; x < 3; x++) {
        for (int y = 0; y < 3; y++) {
          g2.drawRect(
              BOARD_X + x * SQUARE_SIZE * 3,
              BOARD_X + y * SQUARE_SIZE * 3,
              SQUARE_SIZE * 3,
              SQUARE_SIZE * 3);
        }
      }

      for (int x = 0; x < 9; x++) {
        for (int y = 0; y < 9; y++) {
          if (board.get(x, y) != null) {
            g.setFont(new Font("Arial", Font.BOLD, 20));
            if (board.isNew(x, y)) {
              g.setColor(Color.GREEN.darker());
            } else {
              g.setColor(Color.BLACK);
            }

            int digitX = BOARD_Y + x * SQUARE_SIZE + SQUARE_SIZE / 2 - 5;
            int digitY = BOARD_Y + y * SQUARE_SIZE + SQUARE_SIZE / 2 + 5;
            g.drawString("" + board.get(x, y), digitX, digitY);
          } else {
            g.setFont(new Font("Arial", Font.BOLD, 10));
            g.setColor(Color.RED);
            java.util.List<Integer> possibleValues = board.optionsForSquare(x, y);
            if (!possibleValues.isEmpty() && possibleValues.size() <= 5) {
              for (int i = 0; i < possibleValues.size(); i++) {
                int digitX = BOARD_Y + x * SQUARE_SIZE + SQUARE_SIZE / 8 + i * 7;
                int digitY = BOARD_Y + y * SQUARE_SIZE + SQUARE_SIZE / 2 + 5;
                g.drawString("" + possibleValues.get(i), digitX, digitY);
              }
            }
          }
        }
      }
    }
  }

  public void mouseClicked(MouseEvent e) {
    if (e.getButton() == MouseEvent.BUTTON1) {
      board = SudokuSolver.iterate(board);
      repaint();
    } else if (e.getButton() == MouseEvent.BUTTON3) {
      log.info("Right mouse button clicked");

      if (selectedSquare != null) {
        selectedSquare = null;
      } else {
        int x = (e.getX() - SudokuBoardPanel.BOARD_X) / SudokuBoardPanel.SQUARE_SIZE;
        int y = (e.getY() - SudokuBoardPanel.BOARD_Y) / SudokuBoardPanel.SQUARE_SIZE;

        if (x >= 0 && y >= 0 && x < 9 && y < 9) {
          selectedSquare = new Point(x, y);
        }
      }

      repaint();
    }
  }

  public void mousePressed(MouseEvent e) {
    // Not needed
  }

  public void mouseReleased(MouseEvent e) {
    // Not needed
  }

  public void mouseEntered(MouseEvent e) {
    // Not needed
  }

  public void mouseExited(MouseEvent e) {
    // Not needed
  }
}
