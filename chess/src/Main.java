import java.util.Scanner;

public class Main {
    static final Scanner scan = new Scanner(System.in);
    static Board b;
    public static void main(String[] args) {
        b = new Board();
        int s = 1, turn = 0;
        while(s == 1) {
            b.print();
            b.allMoves();
//            b.printMoves();
            if(turn == 0) {
                System.out.println("White's turn: ");
                turn = 1;
            } else {
                System.out.println("Black's turn: ");
                turn = 0;
            }
            System.out.print("1) Enter the position of the piece that you want to move: ");
            int cur, go;
            cur = scan.nextInt();
            System.out.println();
            while(!b.check((turn == 0 ? 1 : 0), cur / 10, cur % 10)) {
                System.out.println("Invalid input for 1");
                System.out.print("Please enter a valid input: ");
                cur = scan.nextInt();
                System.out.println();
            }
            System.out.print("2) Enter the position of the square that you want to move this piece to: ");
            go = scan.nextInt();
            System.out.println();
            while(!b.move(cur / 10, cur % 10, new int[]{go / 10, go % 10})) {
                System.out.println("Invalid input for 2");
                System.out.print("Please enter a valid input: ");
                go = scan.nextInt();
                System.out.println();
            }
            b.setCh(b.updateCheck());
            System.out.println(b.getCh());
            s = b.gameState();
            if(s == 2) System.out.println("White wins");
            else if(s == 3) System.out.println("Black wins");
            else if(s == 0) System.out.println("Draw");
        }
    }
}