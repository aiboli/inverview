

class Connect4 {
    public static void main(String[] args) {
        // Initialize the game
        System.out.println("Welcome to Connect 4!");
        int[] input = {3,2,2,1,2,1,1,0,0,0,0,0};
        Game game = new Game();
        for (int i = 0; i < input.length; i++) {
            if (i%2 == 0) {
                game.play(input[i], 'R');
                game.printBoard();
                System.out.println(">>>>>>>>>>>>>>");
            } else {
                game.play(input[i], 'Y');
                game.printBoard();
                System.out.println(">>>>>>>>>>>>>>");
            }
        }
    }


    public static class Game {
        private char[][] board;
        private char currentPlayer;

        public Game() {
            board = new char[6][7];
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board[0].length; j++) {
                    board[i][j] = '-';
                }
            }
            currentPlayer = 'R'; // Red goes first
        }

        public boolean play(int col, char player) {
            for(int i = 0; i < board.length; i++) {
                if (board[i][col] == '-') {
                    board[i][col] = player;
                    if (checkWin(i, col, player)) {
                        System.out.println("Player " + player + " wins!");
                        return true;
                    }
                    return false;
                }
            }
            return false; // Column is full
        }

        public boolean isColumnAvailable(int col) {
            return board[5][col] == '-'; // Check if top row of column is empty
        }

        public char[][] getBoard() {
            return board;
        }

        // public void play() {
        //     // Game loop
        //     while (true) {
        //         printBoard();
        //         int col = getPlayerMove();

        
        //         if (makeMove(col)) {
        //             if (checkWin()) {
        //                 printBoard();
        //                 System.out.println("Player " + currentPlayer + " wins!");
        //                 break;
        //             }
        //             currentPlayer = (currentPlayer == 'R') ? 'Y' : 'R'; // Switch player
        //         }
        //     }
        // }

        private void printBoard() {
            for (int row = 5; row >= 0; row--) {
                for (int col = 0; col < 7; col++) {
                    System.out.print(board[row][col] + " ");
                }
                System.out.println();
            }
        }

        private boolean checkWin(int row, int col, char player) {
            // check vertical
            int count = 0;
            int countMax = 4;
            for(int i = 0; i < 7; i++) {
                if (board[row][i] == player) {
                    count++;
                    if (count == countMax) {
                        return true;
                    }
                } else {
                    count = 0;
                }
            }
            count = 0;
            // check horizontal
            for(int i = 0; i < 6; i++) {
                if (board[i][col] == player) {
                    count++;
                    if (count == countMax) {
                        return true;
                    }
                } else {
                    count = 0;
                }
            }
            count = 0;
            // check digonose
            int startrow = col >= row ? 0 : row - col;
            int startcol = col >= row ? col - row : 0;
            while(startrow < 6 && startcol < 7) {
                if (board[startrow][startcol] == player) {
                    count++;
                    if (count == countMax) {
                        return true;
                    }
                } else {
                    count = 0;
                }
                startrow++;
                startcol++;
            }
            // check reverse digonose
            count = 0;
            startrow = col + row >= 5 ? 5 : col + row;
            startcol = col + row >= 5 ? col + row - 5 : 0;
            while(startrow >= 0 && startcol < 7) {
                if (board[startrow][startcol] == player) {
                    count++;
                    if (count == countMax) {
                        return true;
                    }
                } else {
                    count = 0;
                }
                startrow--;
                startcol++;
            }

            // Check for a win condition
            return false; // Placeholder
        }
    }
}