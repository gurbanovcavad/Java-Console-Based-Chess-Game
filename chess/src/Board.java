public class Board {
    private Object[][][] board;
    static final String RESET = "\u001B[0m";
    public static final String BLACK = "\u001B[30m";
    public static final String WHITE = "\u001B[33m";
    public final String BLACK_BACKGROUND = "\u001B[40m";
    public final String WHITE_BACKGROUND = "\u001B[47m";
    private final int n = 8;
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
        board[1][2][1] = new Piece('b', 'k', 1, 2);
        board[1][3][1] = new Piece('b', 'B', 1, 3);
        board[1][4][1] = new Piece('b', 'Q', 1, 4);
        board[1][5][1] = new Piece('b', 'K', 1, 5);
        board[1][6][1] = new Piece('b', 'B', 1, 6);
        board[1][7][1] = new Piece('b', 'k', 1, 7);
        board[1][8][1] = new Piece('b', 'R', 1, 8);
        // white pieces
        board[8][1][1] = new Piece('w', 'R', 8, 1);
        board[8][2][1] = new Piece('w', 'k', 8, 2);
        board[8][3][1] = new Piece('w', 'B', 8, 3);
        board[8][4][1] = new Piece('w', 'Q', 8, 4);
        board[8][5][1] = new Piece('w', 'K', 8, 5);
        board[8][6][1] = new Piece('w', 'B', 8, 6);
        board[8][7][1] = new Piece('w', 'k', 8, 7);
        board[8][8][1] = new Piece('w', 'R', 8, 8);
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
                if((Boolean) board[i][j][0]) {
                    Piece p = (Piece) board[i][j][1];
                    System.out.print((p.getColor() == 'w' ? WHITE+BLACK_BACKGROUND : BLACK+WHITE_BACKGROUND) + p.getName() + RESET + " ");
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
    // check if the player chooses a valid piece
    public boolean check(int turn, int i, int j) {
        if(i > 8 || i < 1 || j > 8 || j < 1) return false;
//        Piece p = (Piece) board[i][j][1];
//        System.out.println((p.getColor() == 'w' ? WHITE+BLACK_BACKGROUND : BLACK+WHITE_BACKGROUND) + p.getName() + RESET + " ");
        return (((Boolean) board[i][j][0]) && ((Piece) board[i][j][1]).getColor() == (turn == 0 ? 'w' : 'b'));
    }
    // check if the move is ok
    public boolean move(int i, int j, int[] want) {
        Piece p = (Piece) board[i][j][1];
        Move m = new Move();
        System.out.println(p.getName());
        switch (p.getName()) {
            case 'P':
                return m.pawn(p, want[0], want[1], this.board);
            case 'R':
                return m.rook(p, want[0], want[1], this.board);
            case 'k':
                return m.knight(p, want[0], want[1], this.board);
            case 'B':
                return m.bishop(p, want[0], want[1], this.board);
            case 'Q':
                return m.queen(p, want[0], want[1], this.board);
            case 'K':
                return m.king(p, want[0], want[1], this.board);
            default:
                return false;
        }
    }
    public boolean staleMate() {
        return false;
    }
    // 0 -> white, 1 -> black
    public Object[] mate() {
        return new Object[]{false, 1};
    }
    // 0 -> draw, 2 -> white, 3 -> black, 1 -> the game continues
    public int gameState() {
        if(staleMate()) return 0;
        Object[] a = mate();
        if((Boolean) a[0]) return ((Integer) a[1] == 0 ? 2 : 3);
        return 1;
    }
}