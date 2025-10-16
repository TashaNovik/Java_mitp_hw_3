package src;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Game {
    private final Board board;
    private Player player1;
    private Player player2;
    private Player currentPlayer;

    public Game() {
        board = new Board();
    }

    public static void clearConsole() {
        for (int i = 0; i < 25; i++) {
            System.out.println();
        }
    }

    // Основной игровой цикл
    private void startGameLoop() {
        while (true) {
            clearConsole(); // Очищаем консоль перед каждым ходом
            System.out.println("Текущий ход: " + currentPlayer.getName());
            board.displayBoard();
            currentPlayer.makeMove(board);

            if (checkForWinOrDraw()) {
                clearConsole();
                System.out.println("Игра окончена!");
                board.displayBoard(); // Показать финальное состояние доски
                break;
            }

            switchPlayer();
        }
    }

    public void start() {
        selectGameMode();
        startGameLoop();
    }

    // Смена текущего игрока
    public void switchPlayer() {
        if (currentPlayer == player1) {
            currentPlayer = player2;
        } else {
            currentPlayer = player1;
        }
    }

    // Проверка на победу или ничью
    public boolean checkForWinOrDraw() {
        if (board.checkWin(currentPlayer.getMark())) {
            System.out.println("Поздравляем, " + currentPlayer.getName() + "! Вы победили!");
            return true;
        }
        if (board.isFull()) {
            System.out.println("Игра окончилась вничью!");
            return true;
        }
        return false;
    }

    private void selectGameMode() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Добро пожаловать в Крестики-нолики!");
        System.out.println("Выберите режим игры:");
        System.out.println("1: Человек против Человека");
        System.out.println("2: Человек против Компьютера");

        int choice = 0;
        while (choice != 1 && choice != 2) {
            System.out.print("Ваш выбор: ");
            try {
                choice = scanner.nextInt();
                if (choice != 1 && choice != 2) {
                    System.out.println("Неверный ввод. Пожалуйста, введите 1 или 2.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Неверный ввод. Пожалуйста, введите число 1 или 2.");
                scanner.next(); // Очистка буфера
            }
        }

        player1 = new HumanPlayer("Игрок 1", 'X');
        if (choice == 1) {
            player2 = new HumanPlayer("Игрок 2", 'O');
        } else {
            player2 = new AIPlayer("Компьютер", 'O');
        }

        currentPlayer = player1; // Начинает всегда Игрок 1
    }

}
