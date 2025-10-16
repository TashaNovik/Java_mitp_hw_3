package tictactoe;

import java.util.Random;

public class UnbeatableAIPlayer extends Player {

    public UnbeatableAIPlayer(String name, char mark) {
        super(name, mark);
    }

    @Override
    public void makeMove(Board board) {
        System.out.println(this.name + " (" + this.mark + ") вычисляет лучший ход...");
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Random random = new Random();
        int row, col;
        int size = board.getSize();

        while (true) {
            row = random.nextInt(size);
            col = random.nextInt(size);
            if (board.isCellEmpty(row, col)) {
                board.placeMark(row, col, this.mark);
                System.out.println("Компьютер выбрал ячейку (" + (row + 1) + ", " + (col + 1) + ")");
                break;
            }
        }
    }
}