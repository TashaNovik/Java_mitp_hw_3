package tictactoe;

// Используем enum для типобезопасности
enum PlayerType {
    HUMAN,
    AI,
    UNBEATABLE_AI
}

public class PlayerFactory {

    public static Player createPlayer(PlayerType type, String name, char mark) {
        switch (type) {
            case HUMAN:
                return new HumanPlayer(name, mark);
            case AI:
                return new AIPlayer(name, mark);
            case UNBEATABLE_AI: // Новый case
                return new UnbeatableAIPlayer(name, mark);
            default:
                throw new IllegalArgumentException("Неизвестный тип игрока: " + type);
        }
    }
}