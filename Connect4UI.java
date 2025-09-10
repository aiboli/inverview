import java.awt.*;
import javax.swing.*;

public class Connect4UI extends JFrame {
    private Connect4.Game game;
    private JButton[][] boardButtons;
    private JButton[] columnButtons;
    private JLabel statusLabel;
    private JLabel currentPlayerLabel;
    private char currentPlayer;
    private boolean gameOver;

    public Connect4UI() {
        game = new Connect4.Game();
        currentPlayer = 'R'; // Red starts first
        gameOver = false;
        
        setTitle("Connect 4 Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        initializeComponents();
        layoutComponents();
        
        pack();
        setLocationRelativeTo(null);
    }

    private void initializeComponents() {
        // Initialize board buttons (6 rows x 7 columns)
        boardButtons = new JButton[6][7];
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                boardButtons[row][col] = new JButton();
                boardButtons[row][col].setPreferredSize(new Dimension(80, 80));
                boardButtons[row][col].setBackground(Color.WHITE);
                boardButtons[row][col].setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
                boardButtons[row][col].setEnabled(false); // Board buttons are just for display
            }
        }

        // Initialize column buttons
        columnButtons = new JButton[7];
        for (int col = 0; col < 7; col++) {
            final int column = col;
            columnButtons[col] = new JButton("Column " + (col + 1));
            columnButtons[col].setPreferredSize(new Dimension(80, 40));
            columnButtons[col].addActionListener(e -> makeMove(column));
        }

        // Initialize status and player labels
        statusLabel = new JLabel("Game in progress", JLabel.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        currentPlayerLabel = new JLabel("Current Player: Red", JLabel.CENTER);
        currentPlayerLabel.setFont(new Font("Arial", Font.BOLD, 14));
        currentPlayerLabel.setForeground(Color.RED);
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());

        // Top panel with status and current player
        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        topPanel.add(statusLabel);
        topPanel.add(currentPlayerLabel);
        add(topPanel, BorderLayout.NORTH);

        // Center panel with board
        JPanel boardPanel = new JPanel(new GridLayout(6, 7, 2, 2));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        boardPanel.setBackground(Color.BLUE);
        
        // Add board buttons (row 5 to 0 for proper display - top to bottom)
        for (int row = 5; row >= 0; row--) {
            for (int col = 0; col < 7; col++) {
                boardPanel.add(boardButtons[row][col]);
            }
        }
        add(boardPanel, BorderLayout.CENTER);

        // Bottom panel with column buttons
        JPanel columnPanel = new JPanel(new GridLayout(1, 7, 5, 5));
        columnPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        for (int col = 0; col < 7; col++) {
            columnPanel.add(columnButtons[col]);
        }
        add(columnPanel, BorderLayout.SOUTH);

        // Add new game button
        JPanel buttonPanel = new JPanel();
        JButton newGameButton = new JButton("New Game");
        newGameButton.addActionListener(e -> newGame());
        buttonPanel.add(newGameButton);
        add(buttonPanel, BorderLayout.EAST);
    }

    private void makeMove(int column) {
        if (gameOver) {
            JOptionPane.showMessageDialog(this, "Game is over! Start a new game.");
            return;
        }

        // Check if column is full
        if (!isColumnAvailable(column)) {
            JOptionPane.showMessageDialog(this, "Column is full! Choose another column.");
            return;
        }

        // Make the move using the game logic
        boolean winDetected = game.play(column, currentPlayer);
        
        // Update the UI board
        updateBoard();
        
        // Check for win
        if (winDetected) {
            gameOver = true;
            String winner = (currentPlayer == 'R') ? "Red" : "Yellow";
            statusLabel.setText(winner + " wins!");
            statusLabel.setForeground((currentPlayer == 'R') ? Color.RED : Color.ORANGE);
            disableColumnButtons();
            return;
        }

        // Check for tie (board full)
        if (isBoardFull()) {
            gameOver = true;
            statusLabel.setText("It's a tie!");
            statusLabel.setForeground(Color.GRAY);
            disableColumnButtons();
            return;
        }

        // Switch players
        currentPlayer = (currentPlayer == 'R') ? 'Y' : 'R';
        updateCurrentPlayerLabel();
    }

    private boolean isColumnAvailable(int column) {
        // Check if the top row of the column is empty
        return game.isColumnAvailable(column);
    }

    private boolean isBoardFull() {
        for (int col = 0; col < 7; col++) {
            if (isColumnAvailable(col)) {
                return false;
            }
        }
        return true;
    }

    private void updateBoard() {
        char[][] board = game.getBoard();
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                char cell = board[row][col];
                switch (cell) {
                    case 'R' -> boardButtons[row][col].setBackground(Color.RED);
                    case 'Y' -> boardButtons[row][col].setBackground(Color.YELLOW);
                    default -> boardButtons[row][col].setBackground(Color.WHITE);
                }
            }
        }
    }

    private void updateCurrentPlayerLabel() {
        if (currentPlayer == 'R') {
            currentPlayerLabel.setText("Current Player: Red");
            currentPlayerLabel.setForeground(Color.RED);
        } else {
            currentPlayerLabel.setText("Current Player: Yellow");
            currentPlayerLabel.setForeground(Color.ORANGE);
        }
    }

    private void disableColumnButtons() {
        for (JButton button : columnButtons) {
            button.setEnabled(false);
        }
    }

    private void enableColumnButtons() {
        for (JButton button : columnButtons) {
            button.setEnabled(true);
        }
    }

    private void newGame() {
        game = new Connect4.Game();
        currentPlayer = 'R';
        gameOver = false;
        
        statusLabel.setText("Game in progress");
        statusLabel.setForeground(Color.BLACK);
        updateCurrentPlayerLabel();
        updateBoard();
        enableColumnButtons();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Connect4UI().setVisible(true));
    }
}
