 package com.project;
 import javax.swing.*;
 import java.awt.*;
 import java.awt.event.*;
 @SuppressWarnings("serial")
 public class TicTacToe extends JFrame implements ActionListener {
	    private final JButton[] buttons = new JButton[9];
	    private final JLabel statusLabel = new JLabel("Turn: X", SwingConstants.CENTER);
	    private final JButton resetButton = new JButton("Reset");
	    private char currentPlayer = 'X';
	    private boolean gameOver = false;
	    public TicTacToe() {
	        super("Tic-Tac-Toe");
	        initUI();
	    }
	    private void initUI() {
	        JPanel topPanel = new JPanel(new BorderLayout());
	        resetButton.setFocusable(false);
	        resetButton.addActionListener(e -> resetBoard());
	        topPanel.add(resetButton, BorderLayout.EAST);
	        JPanel board = new JPanel(new GridLayout(3, 3, 5, 5));
	        board.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
	        for (int i = 0; i < 9; i++) {
	            buttons[i] = new JButton("");
	            buttons[i].setFont(new Font(Font.SANS_SERIF, Font.BOLD, 48));
	            buttons[i].setFocusPainted(false);
	            buttons[i].addActionListener(this);
	            board.add(buttons[i]);
	        }

	        statusLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 18));
	        statusLabel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

	        setLayout(new BorderLayout());
	        add(topPanel, BorderLayout.NORTH);
	        add(board, BorderLayout.CENTER);
	        add(statusLabel, BorderLayout.SOUTH);

	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setSize(360, 420);
	        setLocationRelativeTo(null); 
	        setResizable(false);
	    }

	    @Override
	    public void actionPerformed(ActionEvent e) {
	        if (gameOver) return;

	        for (int i = 0; i < 9; i++) {
	            if (e.getSource() == buttons[i]) {
	                if (buttons[i].getText().equals("")) {
	                    buttons[i].setText(String.valueOf(currentPlayer));
	                    buttons[i].setEnabled(false);

	                    if (checkWin(currentPlayer)) {
	                        statusLabel.setText("Player " + currentPlayer + " wins!");
	                        gameOver = true;
	                        highlightWinningCombo(currentPlayer);
	                        return;
	                    } else if (isBoardFull()) {
	                        statusLabel.setText("Draw!");
	                        gameOver = true;
	                        return;
	                    } else {
	                        switchPlayer();
	                        statusLabel.setText("Turn: " + currentPlayer);
	                    }
	                }
	                break;
	            }
	        }
	    }

	    private void switchPlayer() {
	        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
	    }

	    private boolean isBoardFull() {
	        for (JButton b : buttons) {
	            if (b.getText().equals("")) return false;
	        }
	        return true;
	    }

	    private boolean checkWin(char player) {
	        String p = String.valueOf(player);
	        int[][] combos = {
	            {0,1,2}, {3,4,5}, {6,7,8}, 
	            {0,3,6}, {1,4,7}, {2,5,8}, 
	            {0,4,8}, {2,4,6}           
	        };

	        for (int[] c : combos) {
	            if (buttons[c[0]].getText().equals(p) &&
	                buttons[c[1]].getText().equals(p) &&
	                buttons[c[2]].getText().equals(p)) {
	                return true;
	            }
	        }
	        return false;
	    }

	    private void highlightWinningCombo(char player) {
	        String p = String.valueOf(player);
	        int[][] combos = {
	            {0,1,2}, {3,4,5}, {6,7,8},
	            {0,3,6}, {1,4,7}, {2,5,8},
	            {0,4,8}, {2,4,6}
	        };
	        for (int[] c : combos) {
	            if (buttons[c[0]].getText().equals(p) &&
	                buttons[c[1]].getText().equals(p) &&
	                buttons[c[2]].getText().equals(p)) {
	                for (int idx : c) {
	                    buttons[idx].setBackground(Color.YELLOW);
	                }
	                break;
	            }
	        }
	   
	        for (JButton b : buttons) b.setEnabled(false);
	    }

	    private void resetBoard() {
	        for (JButton b : buttons) {
	            b.setText("");
	            b.setEnabled(true);
	            b.setBackground(null);
	        }
	        currentPlayer = 'X';
	        gameOver = false;
	        statusLabel.setText("Turn: X");
	    }
	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> {
	            TicTacToe game = new TicTacToe();
	            game.setVisible(true);
	        });
	    }
	}