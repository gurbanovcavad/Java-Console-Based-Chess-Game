public class Piece {
    private char color, name;
    private int[] position;
    Piece(char color, char name, int i, int j) {
        this.position = new int[2];
        this.position[0] = i;
        this.position[1] = j;
        this.color = color;
        this.name = name;
    }
    public char getName() {
        return name;
    }
    public void setShortName(char name) {
        this.name = name;
    }
    public void move(int i, int j) {
        Move m = new Move();
    }
}
