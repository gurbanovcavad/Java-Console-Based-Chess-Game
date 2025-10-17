import java.awt.image.AreaAveragingScaleFilter;
import java.util.ArrayList;
import java.util.List;

public class Board {
    private Object[][][] board;
    private List<Piece> pieces, wKnights, bKnights, wKing, bKing, wBishops, bBishops, wQueen, bQueen, wRooks, bRooks, wPawns, bPawns;
    private List<Move> moves;
    private List<Object[]> availableMoves;
    // 0 -> there is no check, 1 -> the white king is under attack, 2 -> the black king is under attack
    private int ch = 0;
    final String RESET = "\u001B[0m";
    final String BLACK = "\u001B[30m";
    final String WHITE = "\u001B[37m";
    final String BLACK_BACKGROUND = "\u001B[40m";
    final String WHITE_BACKGROUND = "\u001B[47m";
    private final int n = 8;
    Board() {
        availableMoves = new ArrayList<>();
        pieces = new ArrayList<>();
        moves = new ArrayList<>();
        wKnights = new ArrayList<>();
        bKnights = new ArrayList<>();
        wKing = new ArrayList<>();
        bKing = new ArrayList<>();
        wBishops = new ArrayList<>();
        bBishops = new ArrayList<>();
        wQueen = new ArrayList<>();
        bQueen = new ArrayList<>();
        wRooks = new ArrayList<>();
        bRooks = new ArrayList<>();
        wPawns = new ArrayList<>();
        bPawns = new ArrayList<>();
        this.board = new Object[10][10][2];
        for(int i = 1; i <= n; i++) {
            board[2][i][0] = true;
            board[2][i][1] = new Piece('b', 'P', 2, i);
            bPawns.add((Piece) board[2][i][1]);
            pieces.add((Piece) board[2][i][1]);
            board[7][i][0] = true;
            board[7][i][1] = new Piece('w', 'P', 7, i);
            wPawns.add((Piece) board[7][i][1]);
            pieces.add((Piece) board[7][i][1]);
        }
        for(int i = 1; i <= n; i++) {
            board[1][i][0] = true;
            board[8][i][0] = true;
        }
        // black pieces
        board[1][1][1] = new Piece('b', 'R', 1, 1);
        bRooks.add((Piece) board[1][1][1]);
        pieces.add((Piece) board[1][1][1]);
        board[1][2][1] = new Piece('b', 'k', 1, 2);
        bKnights.add((Piece) board[1][2][1]);
        pieces.add((Piece) board[1][2][1]);
        board[1][3][1] = new Piece('b', 'B', 1, 3);
        bBishops.add((Piece) board[1][3][1]);
        pieces.add((Piece) board[1][3][1]);
        board[1][4][1] = new Piece('b', 'Q', 1, 4);
        bQueen.add((Piece) board[1][4][1]);
        pieces.add((Piece) board[1][4][1]);
        board[1][5][1] = new Piece('b', 'K', 1, 5);
        bKing.add((Piece) board[1][5][1]);
        pieces.add((Piece) board[1][5][1]);
        board[1][6][1] = new Piece('b', 'B', 1, 6);
        bBishops.add((Piece) board[1][6][1]);
        pieces.add((Piece) board[1][6][1]);
        board[1][7][1] = new Piece('b', 'k', 1, 7);
        bKnights.add((Piece) board[1][7][1]);
        pieces.add((Piece) board[1][7][1]);
        board[1][8][1] = new Piece('b', 'R', 1, 8);
        bRooks.add((Piece) board[1][8][1]);
        pieces.add((Piece) board[1][8][1]);
        // white pieces
        board[8][1][1] = new Piece('w', 'R', 8, 1);
        wRooks.add((Piece) board[8][1][1]);
        pieces.add((Piece) board[8][1][1]);
        board[8][2][1] = new Piece('w', 'k', 8, 2);
        wKnights.add((Piece) board[8][2][1]);
        pieces.add((Piece) board[8][2][1]);
        board[8][3][1] = new Piece('w', 'B', 8, 3);
        wBishops.add((Piece) board[8][3][1]);
        pieces.add((Piece) board[8][3][1]);
        board[8][4][1] = new Piece('w', 'Q', 8, 4);
        wQueen.add((Piece) board[8][4][1]);
        pieces.add((Piece) board[8][4][1]);
        board[8][5][1] = new Piece('w', 'K', 8, 5);
        wKing.add((Piece) board[8][5][1]);
        pieces.add((Piece) board[8][5][1]);
        board[8][6][1] = new Piece('w', 'B', 8, 6);
        wBishops.add((Piece) board[8][6][1]);
        pieces.add((Piece) board[8][6][1]);
        board[8][7][1] = new Piece('w', 'k', 8, 7);
        wKnights.add((Piece) board[8][7][1]);
        pieces.add((Piece) board[8][7][1]);
        board[8][8][1] = new Piece('w', 'R', 8, 8);
        wRooks.add((Piece) board[8][8][1]);
        pieces.add((Piece) board[8][8][1]);
        for(int i = 3; i <= 6; i++) {
            for(int j = 1; j <= n; j++) {
                board[i][j][0] = false;
            }
        }
    }
    public boolean checkKnight(Piece p, int i, int j) {
        int c = (p.getColor() == 'w' ? 0 : 1);
        int curi = p.getPosition()[0], curj = p.getPosition()[1];
        if(Math.abs(curi - i) == 2) {
            if(Math.abs(curj - j) == 1) {
                if((Boolean) board[i][j][0]) {
                    if(((Piece) board[i][j][1]).getColor() == c) return false;
                }
                return true;
            } else return false;
        } else if(Math.abs(curj - j) == 2) {
            if(Math.abs(curi - i) == 1) {
                if((Boolean) board[i][j][0]) {
                    if (((Piece) board[i][j][1]).getColor() == c) return false;
                } return true;
            } else return false;
        }
        return false;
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
    // check moves of a pawn
    public void pawnMoves(Piece p) {
        char c = p.getColor();
        int i = p.getPosition()[0], j = p.getPosition()[1];
        if(c == 'w') {
            if(i == 7) {
                if(!((Boolean) board[i - 1][j][0])) availableMoves.add(new Object[]{p, new int[]{i - 1, j}});
                if(!((Boolean) board[i - 2][j][0])) availableMoves.add(new Object[]{p, new int[]{i - 2, j}});
            } else {
                if(!((Boolean) board[i - 1][j][0])) availableMoves.add(new Object[]{p, new int[]{i - 1, j}});
            }
            if(checkPosition(i - 1, j - 1)) {
                if((Boolean) board[i - 1][j - 1][0]) {
                    Piece u = (Piece) board[i - 1][j - 1][1];
                    if(u.getColor() == 'b') availableMoves.add(new Object[]{p, new int[]{i - 1, j - 1}});
                }
            }
            if(checkPosition(i - 1, j + 1)) {
                if((Boolean) board[i - 1][j + 1][0]) {
                    Piece u = (Piece) board[i - 1][j + 1][1];
                    if(u.getColor() == 'b') availableMoves.add(new Object[]{p, new int[]{i - 1, j + 1}});
                }
            }
        } else {
            if(i == 2) {
                if(!((Boolean) board[i + 1][j][0])) availableMoves.add(new Object[]{p, new int[]{i + 1, j}});
                if(!((Boolean) board[i + 2][j][0])) availableMoves.add(new Object[]{p, new int[]{i + 2, j}});
            } else {
                if(!((Boolean) board[i + 1][j][0])) availableMoves.add(new Object[]{p, new int[]{i + 1, j}});
            }
            if(checkPosition(i + 1, j - 1)) {
                if((Boolean) board[i + 1][j - 1][0]) {
                    Piece u = (Piece) board[i + 1][j - 1][1];
                    if(u.getColor() == 'b') availableMoves.add(new Object[]{p, new int[]{i + 1, j - 1}});
                }
            }
            if(checkPosition(i + 1, j + 1)) {
                if((Boolean) board[i + 1][j + 1][0]) {
                    Piece u = (Piece) board[i + 1][j + 1][1];
                    if(u.getColor() == 'b') availableMoves.add(new Object[]{p, new int[]{i + 1, j + 1}});
                }
            }
        }
    }
    // check moves of a knight
    public void knightMoves(Piece p) {
        char c = p.getColor();
        int i = p.getPosition()[0], j = p.getPosition()[1];
        if(checkPosition(i, j - 2)) {
            if(checkPosition(i - 1, j - 2)) {
                if((Boolean) board[i - 1][j - 2][0]) {
                    Piece u = (Piece) board[i - 1][j - 2][1];
                    if(u.getColor() != c) {
                        availableMoves.add(new Object[]{p, new int[]{i - 1, j - 2}});
                    }
                } else {
                    availableMoves.add(new Object[]{p, new int[]{i - 1, j - 2}});
                }
            }
            if(checkPosition(i + 1, j - 2)) {
                if((Boolean) board[i + 1][j - 2][0]) {
                    Piece u = (Piece) board[i + 1][j - 2][1];
                    if(u.getColor() != c) {
                        availableMoves.add(new Object[]{p, new int[]{i + 1, j - 2}});
                    }
                } else {
                    availableMoves.add(new Object[]{p, new int[]{i + 1, j - 2}});
                }
            }
        }
        if(checkPosition(i, j + 2)) {
            if(checkPosition(i - 1, j + 2)) {
                if((Boolean) board[i - 1][j + 2][0]) {
                    Piece u = (Piece) board[i - 1][j + 2][1];
                    if(u.getColor() != c) {
                        availableMoves.add(new Object[]{p, new int[]{i - 1, j + 2}});
                    }
                } else {
                    availableMoves.add(new Object[]{p, new int[]{i - 1, j + 2}});
                }
            }
            if(checkPosition(i + 1, j + 2)) {
                if((Boolean) board[i + 1][j + 2][0]) {
                    Piece u = (Piece) board[i + 1][j + 2][1];
                    if(u.getColor() != c) {
                        availableMoves.add(new Object[]{p, new int[]{i + 1, j + 2}});
                    }
                } else {
                    availableMoves.add(new Object[]{p, new int[]{i + 1, j + 2}});
                }
            }
        }
        if(checkPosition(i - 2, j)) {
            if(checkPosition(i - 2, j - 1)) {
                if((Boolean) board[i - 2][j - 1][0]) {
                    Piece u = (Piece) board[i - 2][j - 1][1];
                    if(u.getColor() != c) {
                        availableMoves.add(new Object[]{p, new int[]{i - 2, j - 1}});
                    }
                } else {
                    availableMoves.add(new Object[]{p, new int[]{i - 2, j - 1}});
                }
            }
            if(checkPosition(i - 2, j + 1)) {
                if((Boolean) board[i - 2][j + 1][0]) {
                    Piece u = (Piece) board[i - 2][j + 1][1];
                    if(u.getColor() != c) {
                        availableMoves.add(new Object[]{p, new int[]{i - 2, j + 1}});
                    }
                } else {
                    availableMoves.add(new Object[]{p, new int[]{i - 2, j + 1}});
                }
            }
        }
        if(checkPosition(i + 2, j)) {
            if(checkPosition(i + 2, j - 1)) {
                if((Boolean) board[i + 2][j - 1][0]) {
                    Piece u = (Piece) board[i + 2][j - 1][1];
                    if(u.getColor() != c) {
                        availableMoves.add(new Object[]{p, new int[]{i + 2, j - 1}});
                    }
                } else {
                    availableMoves.add(new Object[]{p, new int[]{i + 2, j - 1}});
                }
            }
            if(checkPosition(i + 2, j + 1)) {
                if((Boolean) board[i + 2][j + 1][0]) {
                    Piece u = (Piece) board[i + 2][j + 1][1];
                    if(u.getColor() != c) {
                        availableMoves.add(new Object[]{p, new int[]{i + 2, j + 1}});
                    }
                } else {
                    availableMoves.add(new Object[]{p, new int[]{i + 2, j + 1}});
                }
            }
        }
    }
    // check moves of a bishop
    public void bishopMoves(Piece p) {
        char c = p.getColor();
        int i = p.getPosition()[0], j = p.getPosition()[1];
        int l = i - 1, r = j - 1;
        while(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
                break;
            }
            availableMoves.add(new Object[]{p, new int[]{l, r}});
            l--; r--;
        }
        l = i - 1; r = j + 1;
        while(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
                break;
            }
            availableMoves.add(new Object[]{p, new int[]{l, r}});
            l--; r++;
        }
        l = i + 1; r = j + 1;
        while(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
                break;
            }
            availableMoves.add(new Object[]{p, new int[]{l, r}});
            l++; r++;
        }
        l = i + 1; r = j - 1;
        while(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
                break;
            }
            availableMoves.add(new Object[]{p, new int[]{l, r}});
            l++; r--;
        }
    }
    // check moves of a rook
    public void rookMoves(Piece p) {
        char c = p.getColor();
        int i = p.getPosition()[0], j = p.getPosition()[1];
        int l = i, r = j - 1;
        while(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
                break;
            }
            availableMoves.add(new Object[]{p, new int[]{l, r}});
            r--;
        }
        r = j + 1;
        while(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
                break;
            }
            availableMoves.add(new Object[]{p, new int[]{l, r}});
            r++;
        }
        l = i - 1; r = j;
        while(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
                break;
            }
            availableMoves.add(new Object[]{p, new int[]{l, r}});
            l--;
        }
        l = i + 1;
        while(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
                break;
            }
            availableMoves.add(new Object[]{p, new int[]{l, r}});
            l++;
        }
    }
    // check moves of a queen
    public void queenMoves(Piece p) {
        rookMoves(p);
        bishopMoves(p);
    }
    // check moves of a king
    public void kingMoves(Piece p) {
        char c = p.getColor();
        int i = p.getPosition()[0], j = p.getPosition()[1];
        int l = i - 1, r = j - 1;
        if(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
            } else availableMoves.add(new Object[]{p, new int[]{l, r}});
        }
        l = i - 1; r = j + 1;
        if(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
            } else availableMoves.add(new Object[]{p, new int[]{l, r}});
        }
        l = i; r = j + 1;
        if(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
            } else availableMoves.add(new Object[]{p, new int[]{l, r}});
        }
        l = i; r = j - 1;
        if(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
            } else availableMoves.add(new Object[]{p, new int[]{l, r}});
        }
        l = i + 1; r = j + 1;
        if(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
            } else availableMoves.add(new Object[]{p, new int[]{l, r}});
        }
        l = i + 1; r = j - 1;
        if(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
            } else availableMoves.add(new Object[]{p, new int[]{l, r}});
        }
        l = i - 1; r = j;
        if(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
            } else availableMoves.add(new Object[]{p, new int[]{l, r}});
        }
        l = i + 1;
        if(checkPosition(l, r)) {
            if((Boolean) board[l][r][0]) {
                Piece u = (Piece) board[l][r][1];
                if(u.getColor() != c) availableMoves.add(new Object[]{p, new int[]{l, r}});
            } else availableMoves.add(new Object[]{p, new int[]{l, r}});
        }
    }
    // check all the available moves
    public void allMoves() {
        availableMoves = new ArrayList<>();
        for(Piece u: pieces) {
            if(u.isDead()) continue;
            switch(u.getName()) {
                case 'P':
                    pawnMoves(u);
                    break;
                case 'R':
                    rookMoves(u);
                    break;
                case 'k':
                    knightMoves(u);
                    break;
                case 'B':
                    bishopMoves(u);
                    break;
                case 'Q':
                    queenMoves(u);
                    break;
                default:
                    kingMoves(u);
            }
        }
    }
    public boolean checkPosition(int i, int j) {
        return (i > 0 && i < 9 && j < 9 && j > 0);
    }
    public boolean checkWhite() {
        Piece wKing = this.wKing.get(0);
        int[] wk = new int[]{wKing.getPosition()[0], wKing.getPosition()[1]};
        int i = wk[0], j = wk[1];
        // check the black king
        if(checkPosition(i - 1, j - 1) && (Boolean) board[i - 1][j - 1][0]) {
            Piece p = (Piece) board[i - 1][j - 1][1];
            if(p.getColor() == 'b' && p.getName() == 'K') return true;
        }
        if(checkPosition(i - 1, j + 1) && (Boolean) board[i - 1][j + 1][0]) {
            Piece p = (Piece) board[i - 1][j + 1][1];
            if(p.getColor() == 'b' && p.getName() == 'K') return true;
        }
        if(checkPosition(i - 1, j) && (Boolean) board[i - 1][j][0]) {
            Piece p = (Piece) board[i - 1][j][1];
            if(p.getColor() == 'b' && p.getName() == 'K') return true;
        }
        if(checkPosition(i, j - 1) && (Boolean) board[i][j - 1][0]) {
            Piece p = (Piece) board[i][j - 1][1];
            if(p.getColor() == 'b' && p.getName() == 'K') return true;
        }
        if(checkPosition(i, j + 1) && (Boolean) board[i][j + 1][0]) {
            Piece p = (Piece) board[i][j + 1][1];
            if(p.getColor() == 'b' && p.getName() == 'K') return true;
        }
        if(checkPosition(i + 1, j - 1) && (Boolean) board[i + 1][j - 1][0]) {
            Piece p = (Piece) board[i + 1][j - 1][1];
            if(p.getColor() == 'b' && p.getName() == 'K') return true;
        }
        if(checkPosition(i + 1, j + 1) && (Boolean) board[i + 1][j + 1][0]) {
            Piece p = (Piece) board[i + 1][j + 1][1];
            if(p.getColor() == 'b' && p.getName() == 'K') return true;
        }
        if(checkPosition(i + 1, j) && (Boolean) board[i + 1][j][0]) {
            Piece p = (Piece) board[i + 1][j][1];
            if(p.getColor() == 'b' && p.getName() == 'K') return true;
        }
        // check pawn
        if(checkPosition(i - 1, j - 1) && (Boolean) board[i - 1][j - 1][0]) {
            Piece p = (Piece) board[i - 1][j - 1][1];
            if(p.getColor() == 'b' && p.getName() == 'P') return true;
        }
        if(i - 1 > 0 && j + 1 < 9 && (Boolean) board[i - 1][j + 1][0]) {
            Piece p = (Piece) board[i - 1][j + 1][1];
            if(p.getColor() == 'b' && p.getName() == 'P') return true;
        }
        // check rook and queen
        int j1 = j, j2 = j;
        while(true) {
            j1--; j2++;
            if(j1 < 1 && j2 > 8) break;
            if(j1 > 0) {
                if((Boolean) board[i][j1][0]) {
                    Piece p = (Piece) board[i][j1][1];
                    if(p.getColor() == 'b' && (p.getName() == 'R' || p.getName() == 'Q')) {
                        return true;
                    }
                    j1 = -1;
                }
            }
            if(j2 < 9) {
                if((Boolean) board[i][j2][0]) {
                    Piece p = (Piece) board[i][j2][1];
                    if(p.getColor() == 'b' && (p.getName() == 'R' || p.getName() == 'Q')) {
                        return true;
                    }
                    j2 = 9;
                }
            }
        }
        int i1 = i, i2 = i;
        while(true) {
            i1--; i2++;
            if(i1 < 1 && i2 > 8) break;
            if(i1 > 0) {
                if((Boolean) board[i1][j][0]) {
                    Piece p = (Piece) board[i1][j][1];
                    if(p.getColor() == 'b' && (p.getName() == 'R' || p.getName() == 'Q')) {
                        return true;
                    }
                    i1 = -1;
                }
            }
            if(i2 < 9) {
                if((Boolean) board[i2][j][0]) {
                    Piece p = (Piece) board[i2][j][1];
                    if(p.getColor() == 'b' && (p.getName() == 'R' || p.getName() == 'Q')) {
                        return true;
                    }
                    i2 = 9;
                }
            }
        }
        // check bishop and queen
        j1 = j2 = wk[1];
        while(true) {
            i--;
            if(i < 1) break;
            j1--; j2++;
            if(j1 < 1 && j2 > 8) break;
            if(j1 > 0) {
                if((Boolean) board[i][j1][0]) {
                    Piece p = (Piece) board[i][j1][1];
                    if(p.getColor() == 'b' && (p.getName() == 'B' || p.getName() == 'Q')) {
                        return true;
                    }
                    j1 = -1;
                }
            }
            if(j2 < 9) {
                if((Boolean) board[i][j2][0]) {
                    Piece p = (Piece) board[i][j2][1];
                    if(p.getColor() == 'b' && (p.getName() == 'B' || p.getName() == 'Q')) {
                        return true;
                    }
                    j2 = 9;
                }
            }
        }
        i = wk[0];
        j1 = j2 = wk[1];
        while(true) {
            i++;
            if(i > 8) break;
            j1--; j2++;
            if(j1 < 1 && j2 > 8) break;
            if(j1 > 0) {
                if((Boolean) board[i][j1][0]) {
                    Piece p = (Piece) board[i][j1][1];
                    if(p.getColor() == 'b' && (p.getName() == 'B' || p.getName() == 'Q')) {
                        return true;
                    }
                    j1 = -1;
                }
            }
            if(j2 < 9) {
                if((Boolean) board[i][j2][0]) {
                    Piece p = (Piece) board[i][j2][1];
                    if(p.getColor() == 'b' && (p.getName() == 'B' || p.getName() == 'Q')) {
                        return true;
                    }
                    j2 = 9;
                }
            }
        }
        // check knights
        for(Piece u: bKnights) {
            if(u.isDead()) continue;
            if(checkKnight(u, wk[0], wk[1])) {
                return true;
            }
        }
        return false;
    }
    public boolean checkBlack() {
        Piece bKing = this.bKing.get(0);
        int[] bk = new int[]{bKing.getPosition()[0], bKing.getPosition()[1]};
        int i = bk[0], j = bk[1];
        // check the white king
        if(checkPosition(i - 1, j - 1) && (Boolean) board[i - 1][j - 1][0]) {
            Piece p = (Piece) board[i - 1][j - 1][1];
            if(p.getColor() == 'w' && p.getName() == 'K') return true;
        }
        if(checkPosition(i - 1, j + 1) && (Boolean) board[i - 1][j + 1][0]) {
            Piece p = (Piece) board[i - 1][j + 1][1];
            if(p.getColor() == 'w' && p.getName() == 'K') return true;
        }
        if(checkPosition(i - 1, j) && (Boolean) board[i - 1][j][0]) {
            Piece p = (Piece) board[i - 1][j][1];
            if(p.getColor() == 'w' && p.getName() == 'K') return true;
        }
        if(checkPosition(i, j - 1) && (Boolean) board[i][j - 1][0]) {
            Piece p = (Piece) board[i][j - 1][1];
            if(p.getColor() == 'w' && p.getName() == 'K') return true;
        }
        if(checkPosition(i, j + 1) && (Boolean) board[i][j + 1][0]) {
            Piece p = (Piece) board[i][j + 1][1];
            if(p.getColor() == 'w' && p.getName() == 'K') return true;
        }
        if(checkPosition(i + 1, j - 1) && (Boolean) board[i + 1][j - 1][0]) {
            Piece p = (Piece) board[i + 1][j - 1][1];
            if(p.getColor() == 'w' && p.getName() == 'K') return true;
        }
        if(checkPosition(i + 1, j + 1) && (Boolean) board[i + 1][j + 1][0]) {
            Piece p = (Piece) board[i + 1][j + 1][1];
            if(p.getColor() == 'w' && p.getName() == 'K') return true;
        }
        if(checkPosition(i + 1, j) && (Boolean) board[i + 1][j][0]) {
            Piece p = (Piece) board[i + 1][j][1];
            if(p.getColor() == 'w' && p.getName() == 'K') return true;
        }
        // check pawns
        if(i + 1 < 9 && j - 1 > 0 && (Boolean) board[i + 1][j - 1][0]) {
            Piece p = (Piece) board[i + 1][j - 1][1];
            if(p.getColor() == 'w' && p.getName() == 'P') return true;
        }
        if(i + 1 < 9 && j + 1 < 9 && (Boolean) board[i + 1][j + 1][0]) {
            Piece p = (Piece) board[i + 1][j + 1][1];
            if(p.getColor() == 'w' && p.getName() == 'P') return true;
        }
        // check rook and queen
        int j1 = j, j2 = j;
        while(true) {
            j1--; j2++;
            if(j1 < 1 && j2 > 8) break;
            if(j1 > 0) {
                if((Boolean) board[i][j1][0]) {
                    Piece p = (Piece) board[i][j1][1];
                    if(p.getColor() == 'w' && (p.getName() == 'R' || p.getName() == 'Q')) {
                        return true;
                    }
                    j1 = -1;
                }
            }
            if(j2 < 9) {
                if((Boolean) board[i][j2][0]) {
                    Piece p = (Piece) board[i][j2][1];
                    if(p.getColor() == 'w' && (p.getName() == 'R' || p.getName() == 'Q')) {
                        return true;
                    }
                    j2 = 9;
                }
            }
        }
        int i1 = i, i2 = i;
        while(true) {
            i1--; i2++;
            if(i1 < 1 && i2 > 8) break;
            if(i1 > 0) {
                if((Boolean) board[i1][j][0]) {
                    Piece p = (Piece) board[i1][j][1];
                    if(p.getColor() == 'w' && (p.getName() == 'R' || p.getName() == 'Q')) {
                        return true;
                    }
                    i1 = -1;
                }
            }
            if(i2 < 9) {
                if((Boolean) board[i2][j][0]) {
                    Piece p = (Piece) board[i2][j][1];
                    if(p.getColor() == 'w' && (p.getName() == 'R' || p.getName() == 'Q')) {
                        return true;
                    }
                    i2 = 9;
                }
            }
        }
        // check bishop and queen
        j1 = j2 = bk[1];
        while(true) {
            i--;
            if(i < 1) break;
            j1--; j2++;
            if(j1 < 1 && j2 > 8) break;
            if(j1 > 0) {
                if((Boolean) board[i][j1][0]) {
                    Piece p = (Piece) board[i][j1][1];
                    if(p.getColor() == 'w' && (p.getName() == 'B' || p.getName() == 'Q')) {
                        return true;
                    }
                    j1 = -1;
                }
            }
            if(j2 < 9) {
                if((Boolean) board[i][j2][0]) {
                    Piece p = (Piece) board[i][j2][1];
                    if(p.getColor() == 'w' && (p.getName() == 'B' || p.getName() == 'Q')) {
                        return true;
                    }
                    j2 = 9;
                }
            }
        }
        i = bk[0];
        j1 = j2 = bk[1];
        while(true) {
            i++;
            if(i > 8) break;
            j1--; j2++;
            if(j1 < 1 && j2 > 8) break;
            if(j1 > 0) {
                if((Boolean) board[i][j1][0]) {
                    Piece p = (Piece) board[i][j1][1];
                    if(p.getColor() == 'w' && (p.getName() == 'B' || p.getName() == 'Q')) {
                        return true;
                    }
                    j1 = -1;
                }
            }
            if(j2 < 9) {
                if((Boolean) board[i][j2][0]) {
                    Piece p = (Piece) board[i][j2][1];
                    if(p.getColor() == 'w' && (p.getName() == 'B' || p.getName() == 'Q')) {
                        return true;
                    }
                    j2 = 9;
                }
            }
        }
        // check knights
        for(Piece u: wKnights) {
            if(u.isDead()) continue;
            if(checkKnight(u, bk[0], bk[1])) {
                return true;
            }
        }
        return false;
    }
    // check if one of the kings is under attack
    // 0 -> there is no check, 1 -> the white king is under attack, 2 -> the black king is under attack
    public int updateCheck() {
        if(checkWhite()) return 1;
        if(checkBlack()) return 2;
        return 0;
    }
    // check if the player chooses a valid piece
    public boolean check(int turn, int i, int j) {
        if(!((Boolean) board[i][j][0])) return false;
        Piece p = (Piece) board[i][j][1];
        if(i > 8 || i < 1 || j > 8 || j < 1) return false;
        return p.getColor() == (turn == 0 ? 'w' : 'b');
    }
    // check if the move is ok
    public boolean move(int i, int j, int[] want) {
        Piece p = (Piece) board[i][j][1];
        Move m = new Move(p, want[0], want[1]);
        boolean temp = false;
        switch (p.getName()) {
            case 'P':
                temp = m.pawn(this.board);
                if(checkWhite() && p.getColor() == 'w') {
                    m.undo(this.board);
                    return false;
                }
                if(checkBlack() && p.getColor() == 'b') {
                    m.undo(this.board);
                    return false;
                }
                if(temp) moves.add(m);
                return temp;
            case 'R':
                temp = m.rook(this.board);
                if(checkWhite()&& p.getColor() == 'w') {
                    m.undo(this.board);
                    return false;
                }
                if(checkBlack() && p.getColor() == 'b') {
                    m.undo(this.board);
                    return false;
                }
                if(temp) moves.add(m);
                return temp;
            case 'k':
                temp =  m.knight(this.board);
                if(checkWhite() && p.getColor() == 'w') {
                    m.undo(this.board);
                    return false;
                }
                if(checkBlack() && p.getColor() == 'b') {
                    m.undo(this.board);
                    return false;
                }
                if(temp) moves.add(m);
                return temp;
            case 'B':
                temp = m.bishop(this.board);
                if(checkWhite() && p.getColor() == 'w') {
                    m.undo(this.board);
                    return false;
                }
                if(checkBlack() && p.getColor() == 'b') {
                    m.undo(this.board);
                    return false;
                }
                if(temp) moves.add(m);
                return temp;
            case 'Q':
                temp = m.queen(this.board);
                if(checkWhite() && p.getColor() == 'w') {
                    m.undo(this.board);
                    return false;
                }
                if(checkBlack() && p.getColor() == 'b') {
                    m.undo(this.board);
                    return false;
                }
                if(temp) moves.add(m);
                return temp;
            case 'K':
                temp = m.king(this.board);
                if(checkWhite() && p.getColor() == 'w') {
                    m.undo(this.board);
                    return false;
                }
                if(checkBlack() && p.getColor() == 'b') {
                    m.undo(this.board);
                    return false;
                }
                if(temp) moves.add(m);
                return temp;
            default:
                return temp;
        }
    }
    public boolean staleMate() {
        return availableMoves.isEmpty();
    }
    // 0 -> white, 1 -> black
    public Object[] mate() {
            boolean ok = true;
        for(Object[] o: availableMoves) {
            Piece p = (Piece) o[0];
            int[] a = (int[]) o[1];
            Move m = new Move(p, a[0], a[1]);
            if(ch == 1) {
                if(p.getColor() != 'w') continue;
                switch(p.getName()) {
                    case 'P':
                        if(m.pawn(this.board)) {
                            if(!checkWhite()) ok = false;
                            m.undo(this.board);
                        }
                    case 'B':
                        if(m.bishop(this.board)) {
                            if(!checkWhite()) ok = false;
                            m.undo(this.board);
                        }
                    case 'R':
                        if(m.rook(this.board)) {
                            if(!checkWhite()) ok = false;
                            m.undo(this.board);
                        }
                    case 'k':
                        if(m.knight(this.board)) {
                            if(!checkWhite()) ok = false;
                            m.undo(this.board);
                        }
                    case 'Q':
                        if(m.queen(this.board)) {
                            if(!checkWhite()) ok = false;
                            m.undo(this.board);
                        }
                    case 'K':
                        if(m.king(this.board)) {
                            if(!checkWhite()) ok = false;
                            m.undo(this.board);
                        }
                }
            } else {
                if(p.getColor() != 'b') continue;
                switch(p.getName()) {
                    case 'P':
                        if(m.pawn(this.board)) {
                            if(!checkBlack()) ok = false;
                            m.undo(this.board);
                        }
                    case 'B':
                        if(m.bishop(this.board)) {
                            if(!checkBlack()) ok = false;
                            m.undo(this.board);
                        }
                    case 'R':
                        if(m.rook(this.board)) {
                            if(!checkBlack()) ok = false;
                            m.undo(this.board);
                        }
                    case 'k':
                        if(m.knight(this.board)) {
                            if(!checkBlack()) ok = false;
                            m.undo(this.board);
                        }
                    case 'Q':
                        if(m.queen(this.board)) {
                            if(!checkBlack()) ok = false;
                            m.undo(this.board);
                        }
                    case 'K':
                        if(m.king(this.board)) {
                            if(!checkBlack()) ok = false;
                            m.undo(this.board);
                        }
                }
            }
        }
        return new Object[]{ok, (ch + 1 == 2 ? 3 : 2)};
    }
    // 0 -> draw, 2 -> white wins, 3 -> black wins, 1 -> the game continues
    public int gameState() {
        if(ch == 0 && staleMate()) return 0;
        if(ch != 0) {
            Object[] a = mate();
            if((Boolean) a[0]) return (Integer) a[1];
        }
        return 1;
    }
    public void printMoves() {
        for(Object[] o: availableMoves) {
            Piece p = (Piece) o[0];
            int[] a = (int[]) o[1];
            System.out.println(p.getPosition()[0] + " " + p.getPosition()[1] + " " + a[0] + " " + a[1]);
        }
    }
    public int getCh() {
        return ch;
    }
    public void setCh(int ch) {
        this.ch = ch;
    }
}