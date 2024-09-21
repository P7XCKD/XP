import java.util.Scanner;

  

public class ttt {

    static char[][] board = new char[3][3];

    static char currentPlayer = 'X';

  

    public static void main(String[] args) {

        initializeBoard();

        boolean winner = false;

  

        while (!winner && !map()) {

            printBoard();

            playerMove();

            winner = checkWin();

  

            if (!winner) {

                switchPlayer();

            }

        }

  

        printBoard();

        if (winner) {

            System.out.println("player " + currentPlayer + " wins!");

        } else {

            System.out.println("draw!");

        }

    }

  
  

    public static void initializeBoard()

     {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                board[i][j] = '-'; // empty places

            }

        }

    }

  

    public static void printBoard() {

        System.out.println("current board:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(board[i][j] + " ");

            }

            System.out.println();

        }

    }

  

    public static void playerMove() {

        Scanner scanner = new Scanner(System.in);

        int row, col;

  

        while (true) {

            System.out.println("player " + currentPlayer + ", enter your move (row and press enter then column): ");

            row = scanner.nextInt() - 1;

            col = scanner.nextInt() - 1;

  

            if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-') {

                board[row][col] = currentPlayer;

                break;

            } else {

                System.out.println("wrong input");

            }

        }

    }

  

   //switch

    public static void switchPlayer() {

        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';

    }

  

  //win cheker

    public static boolean checkWin() {

        for (int i = 0; i < 3; i++) {

            if (board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) {

                return true;

            }

        }

  

        for (int i = 0; i < 3; i++) {

            if (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer) {

                return true;

            }

        }

  

        if (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) {

            return true;

        }

        if (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer) {

            return true;

        }

  

        return false;

    }

  

    //no space

    public static boolean map() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j] == '-') {

                    return false;

                }

            }

        }

        return true;

    }

}