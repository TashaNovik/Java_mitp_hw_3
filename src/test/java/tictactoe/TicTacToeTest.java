package tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TicTacToeTest {

    @BeforeEach
    void resetSingleton() {
        try {
            java.lang.reflect.Field instance = Game.class.getDeclaredField("instance");
            instance.setAccessible(true);
            instance.set(null, null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void testSingletonInstanceIsTheSame() {
        Board board = new Board.BoardBuilder().build();
        Player p1 = PlayerFactory.createPlayer(PlayerType.HUMAN, "P1", 'X');
        Player p2 = PlayerFactory.createPlayer(PlayerType.HUMAN, "P2", 'O');

        Game game1 = Game.getInstance(board, p1, p2);
        Game game2 = Game.getInstance(board, p1, p2);

        // Проверяем, что оба раза был возвращен ОДИН И ТОТ ЖЕ объект
        assertSame(game1, game2, "Singleton должен всегда возвращать один и тот же экземпляр");
    }

    @Test
    void testPlayerFactoryCreatesCorrectTypes() {
        Player human = PlayerFactory.createPlayer(PlayerType.HUMAN, "Human", 'X');
        Player ai = PlayerFactory.createPlayer(PlayerType.AI, "AI", 'O');

        // Проверяем, что фабрика создает объекты правильных классов
        assertTrue(human instanceof HumanPlayer, "Фабрика должна создавать HumanPlayer");
        assertTrue(ai instanceof AIPlayer, "Фабрика должна создавать AIPlayer");
    }

    @Test
    void testBoardBuilderCustomSizeAndWinLength() {
        Board board = new Board.BoardBuilder()
                .withSize(5)
                .withWinLength(4)
                .build();

        assertEquals(5, board.getSize(), "Builder должен корректно устанавливать размер поля");
        // Примечание: чтобы этот тест работал, вам нужно добавить геттер для winLength в класс Board
        // assertEquals(4, board.getWinLength(), "Builder должен корректно устанавливать длину для победы");
    }

    @Test
    void testHorizontalWinCondition() {
        Board board = new Board.BoardBuilder().withSize(3).build();
        board.placeMark(0, 0, 'X');
        board.placeMark(0, 1, 'X');
        board.placeMark(0, 2, 'X');

        assertTrue(board.checkWin('X'), "Должна быть зафиксирована победа по горизонтали");
        assertFalse(board.checkWin('O'), "Не должно быть победы для другого игрока");
    }

    @Test
    void testVerticalWinCondition() {
        Board board = new Board.BoardBuilder().withSize(3).build();
        board.placeMark(0, 1, 'O');
        board.placeMark(1, 1, 'O');
        board.placeMark(2, 1, 'O');

        assertTrue(board.checkWin('O'), "Должна быть зафиксирована победа по вертикали");
    }

    @Test
    void testNoWinCondition() {
        Board board = new Board.BoardBuilder().withSize(3).build();
        board.placeMark(0, 0, 'X');
        board.placeMark(0, 1, 'O');
        board.placeMark(0, 2, 'X');

        assertFalse(board.checkWin('X'), "Не должно быть победы, если линия не завершена");
        assertFalse(board.checkWin('O'), "Не должно быть победы, если линия не завершена");
    }
}
