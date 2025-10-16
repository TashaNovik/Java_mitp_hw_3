// Используем enum для типобезопасности
enum PlayerType {
    HUMAN,
    AI
}

public class PlayerFactory {

    public static Player createPlayer(PlayerType type, String name, char mark) {
        switch (type) {
            case HUMAN:
                return new HumanPlayer(name, mark);
            case AI:
                return new AIPlayer(name, mark);
            default:
                // В теории, сюда мы никогда не попадем благодаря enum
                throw new IllegalArgumentException("Неизвестный тип игрока: " + type);
        }
    }
}