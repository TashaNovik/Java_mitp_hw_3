package src;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Game {

    private static Game instance;

    private final Board board;
    private Player player1;
    private Player player2;
    private Player currentPlayer;

    private Game(Board board, Player player1, Player player2) {
        this.board = board;
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = this.player1; // Начинает всегда игрок 1
    }

    public static Game getInstance(Board board, Player player1, Player player2) {
        if (instance == null) {
            instance = new Game(board, player1, player2);
        }
        return instance;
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

}
