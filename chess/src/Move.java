public class Move {
    private int[] start, end;
    private Piece p, killedPiece;
    private boolean killed;
    public Move(Piece p, int i, int j) {
        this.p = p;
        this.start = new int[]{p.getPosition()[0], p.getPosition()[1]};
        this.end = new int[]{i, j};
        this.killed = false;
    }
    public int color(Piece p) {
        return (p.getColor() == 'w' ? 0 : 1);
    }
    public boolean pawn(Object[][][] board) {
        int c = (p.getColor() == 'w' ? 0 : 1);
        int curi = start[0], curj = start[1], i = end[0], j = end[1];
        System.out.println("Checking: " + curi + " " + curj + " " + i + " " + j);
        if(curj != j && Math.abs(j - curj) == 1) {
            if(!((Boolean) board[i][j][0])) return false;
            if(c == 0) {
                if(i != curi - 1) return false;
                p.setPosition(new int[]{i, j});
                ((Piece) board[i][j][1]).setDead(true);
                killedPiece = (Piece) board[i][j][1];
                this.killed = true;
                board[i][j][1] = p;
                board[curi][curj][0] = false;
                return true;
            }
            if(i != curi + 1) return false;
            p.setPosition(new int[]{i, j});
            ((Piece) board[i][j][1]).setDead(true);
            killedPiece = (Piece) board[i][j][1];
            this.killed = true;
            board[i][j][1] = p;
            board[curi][curj][0] = false;
            return true;
        }
        if(c == 0) {
            if(i == curi - 1) {
                if((Boolean) board[i][j][0]) return false;
                p.setPosition(new int[]{i, j});
                board[curi][curj][0] = false;
                board[i][j][1] = p;
                board[i][j][0] = true;
                return true;
            }
            if(i == curi - 2 && curi == 7) {
                if((Boolean) board[i][j][0] || (Boolean) board[i + 1][j][0]) return false;
                p.setPosition(new int[]{i, j});
                board[curi][curj][0] = false;
                board[i][j][0] = true;
                board[i][j][1] = p;
                return true;
            }
            return false;
        }
        if(i == curi + 1) {
            if((Boolean) board[i][j][0]) return false;
            p.setPosition(new int[]{i, j});
            board[curi][curj][0] = false;
            board[i][j][0] = true;
            board[i][j][1] = p;
            return true;
        }
        if(i == curi + 2 && curi == 2) {
            if((Boolean) board[i][j][0] || (Boolean) board[i - 1][j][0]) return false;
            p.setPosition(new int[]{i, j});
            board[curi][curj][0] = false;
            board[i][j][0] = true;
            board[i][j][1] = p;
            return true;
        }
        return false;
    }
    public boolean rook(Object[][][] board) {
        int c = (p.getColor() == 'w' ? 0 : 1);
        int curi = start[0], curj = start[1], i = end[0], j = end[1];
        if(i == curi) {
           if(curj > j) {
               for(int k = j + 1; k < curj; k++) {
                   if((Boolean) board[i][k][0]) return false;
               }
           } else if(j > curj) {
                for(int k = curj + 1; k < j; k++) {
                    if((Boolean) board[i][k][0]) return false;
                }
           } else return false;
            if((Boolean) board[i][j][0]) {
                if(color((Piece) board[i][j][1]) == c) return false;
                p.setPosition(new int[]{i, j});
                ((Piece) board[i][j][1]).setDead(true);
                killedPiece = (Piece) board[i][j][1];
                this.killed = true;
                board[i][j][1] = p;
                board[curi][curj][0] = false;
                return true;
            } else {
                p.setPosition(new int[]{i, j});
                board[i][j][1] = p;
                board[i][j][0] = true;
                board[curi][curj][0] = false;
                return true;
            }
        } else if(j == curj) {
            if(curi > i) {
                for(int k = i + 1; k < curi; k++) {
                    if((Boolean) board[k][j][0]) return false;
                }
            } else if(i > curi) {
                for(int k = curi + 1; k < i; k++) {
                    if((Boolean) board[k][j][0]) return false;
                }
            } else return false;
            if((Boolean) board[i][j][0]) {
                if(color((Piece) board[i][j][1]) == c) return false;
                p.setPosition(new int[]{i, j});
                ((Piece) board[i][j][1]).setDead(true);
                killedPiece = (Piece) board[i][j][1];
                this.killed = true;
                board[i][j][1] = p;
                board[curi][curj][0] = false;
                return true;
            } else {
                p.setPosition(new int[]{i, j});
                board[i][j][1] = p;
                board[i][j][0] = true;
                board[curi][curj][0] = false;
                return true;
            }
        }
        return false;
    }
    public boolean knight(Object[][][] board) {
        int c = (p.getColor() == 'w' ? 0 : 1);
        int curi = start[0], curj = start[1], i = end[0], j = end[1];
        if(Math.abs(curi - i) == 2) {
            if(Math.abs(curj - j) == 1) {
                if((Boolean) board[i][j][0]) {
                    if(color((Piece) board[i][j][1]) == c) return false;
                    ((Piece) board[i][j][1]).setDead(true);
                    killedPiece = (Piece) board[i][j][1];
                    this.killed = true;
                    board[i][j][1] = p;
                    board[curi][curj][0] = false;
                    p.setPosition(new int[]{i, j});
                } else {
                    board[i][j][0] = true;
                    board[curi][curj][0] = false;
                    board[i][j][1] = p;
                    p.setPosition(new int[]{i, j});
                }
                return true;
            } else return false;
        } else if(Math.abs(curj - j) == 2) {
            if(Math.abs(curi - i) == 1) {
                if((Boolean) board[i][j][0]) {
                    if(color((Piece) board[i][j][1]) == c) return false;
                    ((Piece) board[i][j][1]).setDead(true);
                    killedPiece = (Piece) board[i][j][1];
                    this.killed = true;
                    board[curi][curj][0] = false;
                    board[i][j][1] = p;
                    p.setPosition(new int[]{i, j});
                } else {
                    board[i][j][0] = true;
                    board[curi][curj][0] = false;
                    board[i][j][1] = p;
                    p.setPosition(new int[]{i, j});
                }
                return true;
            } else return false;
        }
        return false;
    }
    public boolean bishop(Object[][][] board) {
        int c = (p.getColor() == 'w' ? 0 : 1);
        int curi = start[0], curj = start[1], i = end[0], j = end[1];
        if(Math.abs(curi - i) == Math.abs(curj - j)) {
            if(curi > i) {
                if(curj > j) {
                    for(int k = 1; k < Math.abs(curi - i); k++) {
                        if((Boolean) board[curi - k][curj - k][0]) return false;
                    }
                } else {
                    for(int k = 1; k < Math.abs(curi - i); k++) {
                        if((Boolean) board[curi - k][curj + k][0]) return false;
                    }
                }
                if((Boolean) board[i][j][0]) {
                    if(color((Piece) board[i][j][1]) == c) return false;
                    ((Piece) board[i][j][1]).setDead(true);
                    killedPiece = (Piece) board[i][j][1];
                    this.killed = true;
                    board[i][j][1] = p;
                    board[curi][curj][0] = false;
                    p.setPosition(new int[]{i, j});
                } else {
                    board[i][j][0] = true;
                    board[curi][curj][0] = false;
                    board[i][j][1] = p;
                    p.setPosition(new int[]{i, j});
                }
                return true;
            } else {
                if(curj > j) {
                    for(int k = 1; k < Math.abs(curi - i); k++) {
                        if((Boolean) board[curi + k][curj - k][0]) return false;
                    }
                } else {
                    for(int k = 1; k < Math.abs(curi - i); k++) {
                        if((Boolean) board[curi + k][curj + k][0]) return false;
                    }
                }
                if((Boolean) board[i][j][0]) {
                    if(color((Piece) board[i][j][1]) == c) return false;
                    ((Piece) board[i][j][1]).setDead(true);
                    killedPiece = (Piece) board[i][j][1];
                    this.killed = true;
                    board[i][j][1] = p;
                    board[curi][curj][0] = false;
                    p.setPosition(new int[]{i, j});
                } else {
                    board[i][j][0] = true;
                    board[curi][curj][0] = false;
                    board[i][j][1] = p;
                    p.setPosition(new int[]{i, j});
                }
                return true;
            }
        }
        return false;
    }
    public boolean queen(Object[][][] board) {
        int curi = start[0], curj = start[1], i = end[0], j = end[1];
        if(this.rook(board) || this.bishop(board)) return true;
        return false;
    }
    public boolean king(Object[][][] board) {
        int c = (p.getColor() == 'w' ? 0 : 1);
        int curi = start[0], curj = start[1], i = end[0], j = end[1];
        if((Math.abs(curi - i) == 1 && Math.abs(curi - i) == Math.abs(curj - j))
                || (i == curi && Math.abs(j - curj) == 1)
                || (j == curj && Math.abs(i - curi) == 1)) {
            if((Boolean) board[i][j][0]) {
                if(color((Piece) board[i][j][1]) == c) return false;
                ((Piece) board[i][j][1]).setDead(true);
                killedPiece = (Piece) board[i][j][1];
                this.killed = true;
                board[i][j][1] = p;
                board[curi][curj][0] = false;
                p.setPosition(new int[]{i, j});
            } else {
                board[i][j][0] = true;
                board[curi][curj][0] = false;
                board[i][j][1] = p;
                p.setPosition(new int[]{i, j});
            }
            return true;
        }
        return false;
    }
    public void undo(Object[][][] board) {
        if(this.killed) {
            killedPiece.setDead(false);
            p.setPosition(new int[]{start[0], start[1]});
            board[start[0]][start[1]][1] = p;
            board[end[0]][end[1]][1] = killedPiece;
        }
        board[end[0]][end[1]][0] = false;
        board[start[0]][start[1]][0] = true;
        p.setPosition(new int[]{start[0], start[1]});
        board[start[0]][start[1]][1] = p;
    }
}