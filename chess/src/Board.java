import java.util.List;

public class Board {
    private Object[][][] board;
    private int n = 8;
    Board() {
        this.board = new Object[10][10][2];
        for(int i = 1; i <= n; i++) {
            board[2][i][0] = true;
            board[2][i][1] = new Piece('b', 'P', 2, i);
            board[7][i][0] = true;
            board[7][i][1] = new Piece('w', 'P', 7, i);
        }
        for(int i = 1; i <= n; i++) {
            board[1][i][0] = true;
            board[8][i][0] = true;
        }
        // black pieces
        board[1][1][1] = new Piece('b', 'R', 1, 1);
        board[1][2][1] = new Piece('b', 'k', 1, 1);
        board[1][3][1] = new Piece('b', 'B', 1, 1);
        board[1][4][1] = new Piece('b', 'Q', 1, 1);
        board[1][5][1] = new Piece('b', 'K', 1, 1);
        board[1][6][1] = new Piece('b', 'B', 1, 1);
        board[1][7][1] = new Piece('b', 'k', 1, 1);
        board[1][8][1] = new Piece('b', 'R', 1, 1);
        // white pieces
        board[8][1][1] = new Piece('w', 'R', 1, 1);
        board[8][2][1] = new Piece('w', 'k', 1, 1);
        board[8][3][1] = new Piece('w', 'B', 1, 1);
        board[8][4][1] = new Piece('w', 'Q', 1, 1);
        board[8][5][1] = new Piece('w', 'K', 1, 1);
        board[8][6][1] = new Piece('w', 'B', 1, 1);
        board[8][7][1] = new Piece('w', 'k', 1, 1);
        board[8][8][1] = new Piece('w', 'R', 1, 1);
        for(int i = 3; i <= 6; i++) {
            for(int j = 1; j <= n; j++) {
                board[i][j][0] = false;
            }
        }
    }
    // print the board
    public void print() {
        for(int i = 1; i <= n; i++) {
            System.out.print(i + "  ");
            for(int j = 1; j <= n; j++) {
                if((Boolean) board[i][j][0] == true) {
                    System.out.print(((Piece) board[i][j][1]).getName() + " ");
                } else {
                    System.out.print("- ");
                }
            }
            System.out.println();
        }
        System.out.print("   ");
        for(int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
    // check if the move is eligible
    public boolean check(Piece p, int[][] want) {
        return true;
    }
}
