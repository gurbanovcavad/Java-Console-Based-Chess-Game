public class Move {
    public boolean pawn(Piece p, int i, int j, Object[][][] board) {
        int c = (p.getColor() == 'w' ? 0 : 1);
        int curi = p.getPosition()[0], curj = p.getPosition()[1];
        System.out.println("checking: " + curi + " " + curj + " " + i + " " + j);
        if(curj != j) {
            if(!((Boolean) board[i][j][0])) return false;
            if(c == 0) {
                if(j != curj + 1 || i != curi - 1) return false;
                p.setPosition(new int[]{i, j});
                board[i][j][1] = p;
                board[curi][curj][0] = false;
                return true;
            }
            if(j != curj - 1 || i != curi + 1) return false;
            p.setPosition(new int[]{i, j});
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
    public boolean rook(Piece p, int i, int j, Object[][] board) {
        return false;
    }
    public boolean knight(Piece p, int i, int j, Object[][] board) {
        return false;
    }
    public boolean bishop(Piece p, int i, int j, Object[][] board) {
        return false;
    }
    public boolean queen(Piece p, int i, int j, Object[][] board) {
        return false;
    }
    public boolean king(Piece p, int i, int j, Object[][] board) {
        return false;
    }
}