public class Move {
    public int color(Piece p) {
        return (p.getColor() == 'w' ? 0 : 1);
    }
    public boolean pawn(Piece p, int i, int j, Object[][][] board) {
        int c = (p.getColor() == 'w' ? 0 : 1);
        int curi = p.getPosition()[0], curj = p.getPosition()[1];
        if(curj != j) {
            if(!((Boolean) board[i][j][0])) return false;
            if(c == 0) {
                if(j != curj + 1 || i != curi - 1) return false;
                p.setPosition(new int[]{i, j});
                ((Piece) board[i][j][1]).setDead(true);
                board[i][j][1] = p;
                board[curi][curj][0] = false;
                return true;
            }
            if(j != curj - 1 || i != curi + 1) return false;
            p.setPosition(new int[]{i, j});
            ((Piece) board[i][j][1]).setDead(true);
            board[i][j][1] = p;
            board[curi][curj][0] = false;
            return true;
        }
        if(c == 0) {
            if(i == curi - 1) {
                if((Boolean) board[i][j][0]) return false;
                p.setPosition(new int[]{i, j});
                board[curi][curj][0] = false;
                board[i][j][0] = true;
                board[i][j][1] = p;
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
    public boolean rook(Piece p, int i, int j, Object[][][] board) {
        int c = (p.getColor() == 'w' ? 0 : 1);
        int curi = p.getPosition()[0], curj = p.getPosition()[1];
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
    public boolean knight(Piece p, int i, int j, Object[][][] board) {
        int c = (p.getColor() == 'w' ? 0 : 1);
        int curi = p.getPosition()[0], curj = p.getPosition()[1];
        if(Math.abs(curi - i) == 2) {
            if(Math.abs(curj - j) == 1) {
                if((Boolean) board[i][j][0]) {
                    if(color((Piece) board[i][j][1]) == c) return false;
                    ((Piece) board[i][j][1]).setDead(true);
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
    public boolean bishop(Piece p, int i, int j, Object[][][] board) {
        int c = (p.getColor() == 'w' ? 0 : 1);
        int curi = p.getPosition()[0], curj = p.getPosition()[1];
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
    public boolean queen(Piece p, int i, int j, Object[][][] board) {
        int c = (p.getColor() == 'w' ? 0 : 1);
        int curi = p.getPosition()[0], curj = p.getPosition()[1];
        return false;
    }
    public boolean king(Piece p, int i, int j, Object[][][] board) {
        int c = (p.getColor() == 'w' ? 0 : 1);
        int curi = p.getPosition()[0], curj = p.getPosition()[1];
        return false;
    }
}