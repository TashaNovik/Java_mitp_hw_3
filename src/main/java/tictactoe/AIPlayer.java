package tictactoe;
import java.util.Random;

public class AIPlayer extends Player {

    public AIPlayer(String name, char mark) {
        super(name, mark);
    }

    @Override
    public void makeMove(Board board) {
        System.out.println(this.name + " (" + this.mark + ") делает ход...");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Random random = new Random();
        int row, col;

        while (true) {
            row = random.nextInt(3);
            col = random.nextInt(3);

            if (board.isCellEmpty(row, col)) {
                board.placeMark(row, col, this.mark);
                System.out.println("Компьютер выбрал ячейку (" + (row + 1) + ", " + (col + 1) + ")");
                break;
            }
        }
    }


}
