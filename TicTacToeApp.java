public class TicTacToeApp{
    
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        System.out.println("Welcome to Tic-Tac-Toe!");
        createBoard();
        printBoard();
    }

   
    public static void createBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

 
    public static void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                // Prints each cell followed by a divider
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }
}