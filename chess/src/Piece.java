public class Piece {
    private char color, name;
    private int[] position;
    private boolean isDead = false;
    Piece(char color, char name, int i, int j) {
        this.position = new int[2];
        this.position[0] = i;
        this.position[1] = j;
        this.color = color;
        this.name = name;
    }
    public char getColor() {
        return color;
    }
    public void setColor(char color) {
        this.color = color;
    }
    public char getName() {
        return name;
    }
    public void setShortName(char name) {
        this.name = name;
    }
    public int[] getPosition() {
        return position;
    }
    public void setPosition(int[] position) {
        this.position = position;
    }

    public void setName(char name) {
        this.name = name;
    }

    public boolean isDead() {
        return isDead;
    }

    public void setDead(boolean dead) {
        isDead = dead;
    }
}
