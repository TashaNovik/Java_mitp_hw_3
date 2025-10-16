package tictactoe;

import java.util.Scanner;
import java.util.InputMismatchException;

public class HumanPlayer extends Player {

    public HumanPlayer(String name, char mark) {
        super(name, mark);
    }

    @Override
    public void makeMove(Board board) {
        Scanner scanner = new Scanner(System.in);
        int row, col;

        while (true) {
            System.out.println(name + " (" + mark + "), введите ваш ход (строка и столбец от 1 до 3): ");
            try {
                row = scanner.nextInt() - 1;
                col = scanner.nextInt() - 1;

                if (row >= 0 && row < 3 && col >= 0 && col < 3 && board.isCellEmpty(row, col)) {
                    board.placeMark(row, col, mark);
                    break;
                } else {
                    System.out.println("Этот ход невозможен. Ячейка занята или вне поля. Попробуйте снова.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Введите, пожалуйста, два числа, разделенных пробелом.");
                scanner.next();
            }
        }
    }
}