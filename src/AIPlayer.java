package src;
import java.util.Random;

public class AIPlayer extends Player {

    public AIPlayer(String name, char mark) {
        super(name, mark);
    }

    @Override
    public void makeMove(Board board) {
        // AI "думает" для большей реалистичности
        System.out.println(this.name + " (" + this.mark + ") делает ход...");
        try {
            Thread.sleep(1000); // Пауза в 1 секунду
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Random random = new Random();
        int row, col;

        while (true) {
            row = random.nextInt(3); // Генерирует случайное число от 0 до 2
            col = random.nextInt(3);

            // Проверяем, свободна ли выбранная случайным образом ячейка
            if (board.isCellEmpty(row, col)) {
                board.placeMark(row, col, this.mark);
                System.out.println("Компьютер выбрал ячейку (" + (row + 1) + ", " + (col + 1) + ")");
                break; // Выходим из цикла, ход сделан
            }
        }
    }


}
