import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Теперь Main отвечает за настройку и запуск

        // 1. Выбор режима игры
        Scanner scanner = new Scanner(System.in);
        System.out.println("Добро пожаловать в Крестики-нолики!");
        System.out.println("Выберите режим игры:");
        System.out.println("1: Человек против Человека");
        System.out.println("2: Человек против Компьютера");

        int choice = getGameModeChoice(scanner);

        // 2. Создание зависимостей с помощью Builder и Factory
        Board board = new Board.BoardBuilder()
                .withSize(3) // Можно легко поменять на другой размер
                .build();

        Player player1 = PlayerFactory.createPlayer(PlayerType.HUMAN, "Игрок 1", 'X');
        Player player2;
        if (choice == 1) {
            player2 = PlayerFactory.createPlayer(PlayerType.HUMAN, "Игрок 2", 'O');
        } else {
            player2 = PlayerFactory.createPlayer(PlayerType.AI, "Компьютер", 'O');
        }

        // 3. Внедрение зависимостей и получение экземпляра Game через Singleton
        Game game = Game.getInstance(board, player1, player2);

        // 4. Запуск игры
        game.start();
    }

    private static int getGameModeChoice(Scanner scanner) {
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
        return choice;
    }
}