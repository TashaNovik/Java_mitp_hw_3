package tictactoe;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main - точка входа в приложение и композиционный корень.
 * Этот класс отвечает за:
 * 1. Взаимодействие с пользователем для выбора режима игры.
 * 2. Создание всех необходимых зависимостей (Board, Players) с использованием
 * шаблонов Builder и Factory.
 * 3. Внедрение этих зависимостей в синглтон Game.
 * 4. Запуск игрового процесса.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        displayWelcomeMessage();
        int choice = getGameModeChoice(scanner, 3);
        Board board = new Board.BoardBuilder()
                .withSize(3)
                .withWinLength(3)
                .build();

        System.out.println("\nСоздано стандартное поле 3x3. Игра начинается!");

        Player player1 = PlayerFactory.createPlayer(PlayerType.HUMAN, "Игрок 1", 'X');
        Player player2;

        if (choice == 1) {
            player2 = PlayerFactory.createPlayer(PlayerType.HUMAN, "Игрок 2", 'O');
        } else if (choice == 2) {
            player2 = PlayerFactory.createPlayer(PlayerType.AI, "Компьютер", 'O');
        } else {
            player2 = PlayerFactory.createPlayer(PlayerType.UNBEATABLE_AI, "Скайнет", 'O');
        }
        Game game = Game.getInstance(board, player1, player2);
        game.start();
        scanner.close();
    }

    /**
     * Отображает приветственное сообщение и меню выбора режима.
     */
    private static void displayWelcomeMessage() {
        System.out.println("======================================");
        System.out.println("Добро пожаловать в Крестики-нолики!");
        System.out.println("======================================");
        System.out.println("\nВыберите режим игры:");
        System.out.println("1: Человек против Человека");
        System.out.println("2: Человек против Компьютера (простой)");
        System.out.println("3: Человек против Компьютера (непобедимый)");
    }

    /**
     * Получает от пользователя корректный выбор режима игры.
     * Метод будет запрашивать ввод до тех пор, пока не будет введено корректное число.
     *
     * @param scanner   Экземпляр Scanner для чтения ввода.
     * @param maxChoice Максимальное допустимое число для выбора.
     * @return Выбранное пользователем число.
     */
    private static int getGameModeChoice(Scanner scanner, int maxChoice) {
        int choice = 0;
        while (choice < 1 || choice > maxChoice) {
            System.out.print("Ваш выбор (1-" + maxChoice + "): ");
            try {
                choice = scanner.nextInt();
                if (choice < 1 || choice > maxChoice) {
                    System.out.println("Ошибка! Введите число от 1 до " + maxChoice + ".");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Пожалуйста, введите число.");
                scanner.next();
            }
        }
        return choice;
    }
}