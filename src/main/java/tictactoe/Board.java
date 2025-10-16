package tictactoe;

/**
 * Класс Board представляет игровое поле для игры "Крестики-нолики".
 * Он отвечает за хранение состояния поля, его отображение,
 * размещение меток и проверку условий победы или ничьей.
 * Создание экземпляра класса осуществляется с помощью вложенного шаблона Builder.
 */
public class Board {
    private final char[][] grid;
    private final int size;
    private final int winLength;

    /**
     * Приватный конструктор, который вызывается из BoardBuilder.
     * @param builder объект строителя, содержащий конфигурацию поля.
     */
    private Board(BoardBuilder builder) {
        this.size = builder.size;
        this.winLength = builder.winLength;

        if (this.winLength > this.size) {
            throw new IllegalArgumentException("Длина для победы не может быть больше размера поля.");
        }

        this.grid = new char[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = ' '; // Инициализируем поле пустыми символами
            }
        }
    }

    /**
     * Отображает текущее состояние игрового поля в консоли.
     */
    public void displayBoard() {
        for (int i = 0; i < size; i++) {
            System.out.print(" ");
            for (int j = 0; j < size; j++) {
                System.out.print(grid[i][j]);
                if (j < size - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
            if (i < size - 1) {
                for (int k = 0; k < size; k++) {
                    System.out.print("----");
                }
                System.out.println();
            }
        }
        System.out.println();
    }

    /**
     * Проверяет, является ли указанная ячейка пустой.
     * @param row номер строки.
     * @param col номер столбца.
     * @return true, если ячейка пуста, иначе false.
     */
    public boolean isCellEmpty(int row, int col) {
        return grid[row][col] == ' ';
    }

    /**
     * Размещает метку игрока (X или O) в указанной ячейке.
     * @param row номер строки.
     * @param col номер столбца.
     * @param mark метка игрока.
     */
    public void placeMark(int row, int col, char mark) {
        if (row >= 0 && row < size && col >= 0 && col < size) {
            grid[row][col] = mark;
        }
    }

    /**
     * Проверяет, заполнено ли все поле (условие ничьей).
     * @return true, если на поле нет свободных ячеек, иначе false.
     */
    public boolean isFull() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Универсальный метод проверки победы для указанной метки.
     * Проверяет все горизонтали, вертикали и диагонали.
     * @param mark метка игрока для проверки.
     * @return true, если игрок с данной меткой победил, иначе false.
     */
    public boolean checkWin(char mark) {
        return checkHorizontally(mark) || checkVertically(mark) || checkDiagonally(mark);
    }

    /**
     * Вспомогательный метод для проверки одной линии в заданном направлении.
     */
    private boolean checkLine(char mark, int r, int c, int dr, int dc) {
        for (int i = 0; i < winLength; i++) {
            if (grid[r + i * dr][c + i * dc] != mark) {
                return false;
            }
        }
        return true;
    }

    private boolean checkHorizontally(char mark) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j <= size - winLength; j++) {
                if (checkLine(mark, i, j, 0, 1)) return true;
            }
        }
        return false;
    }

    private boolean checkVertically(char mark) {
        for (int i = 0; i <= size - winLength; i++) {
            for (int j = 0; j < size; j++) {
                if (checkLine(mark, i, j, 1, 0)) return true;
            }
        }
        return false;
    }

    private boolean checkDiagonally(char mark) {
        // Главные диагонали (сверху-слева -> вниз-вправо)
        for (int i = 0; i <= size - winLength; i++) {
            for (int j = 0; j <= size - winLength; j++) {
                if (checkLine(mark, i, j, 1, 1)) return true;
            }
        }
        // Побочные диагонали (сверху-справа -> вниз-влево)
        for (int i = 0; i <= size - winLength; i++) {
            for (int j = winLength - 1; j < size; j++) {
                if (checkLine(mark, i, j, 1, -1)) return true;
            }
        }
        return false;
    }

    /**
     * Возвращает размер поля (N для поля N x N).
     * @return размер поля.
     */
    public int getSize() {
        return size;
    }

    /**
     * Шаблон "Строитель" для гибкого создания и конфигурации объекта Board.
     */
    public static class BoardBuilder {
        private int size = 3;
        private int winLength = 3;

        /**
         * Устанавливает размер игрового поля (N x N).
         * Если длина для победы не была задана явно, она становится равной размеру.
         * @param size размер поля (должен быть >= 3).
         * @return этот же объект BoardBuilder для цепочки вызовов.
         */
        public BoardBuilder withSize(int size) {
            if (size < 3) {
                throw new IllegalArgumentException("Размер поля не может быть меньше 3.");
            }
            this.size = size;
            // Обновляем winLength по умолчанию, если он не подходит новому размеру
            if (this.winLength < 3 || this.winLength > size) {
                this.winLength = size;
            }
            return this;
        }

        /**
         * Устанавливает количество меток в ряд, необходимое для победы.
         * @param winLength длина победной линии (должна быть >= 3).
         * @return этот же объект BoardBuilder для цепочки вызовов.
         */
        public BoardBuilder withWinLength(int winLength) {
            if (winLength < 3) {
                throw new IllegalArgumentException("Длина для победы не может быть меньше 3.");
            }
            this.winLength = winLength;
            return this;
        }

        /**
         * Создает и возвращает сконфигурированный объект Board.
         * @return новый экземпляр Board.
         */
        public Board build() {
            return new Board(this);
        }
    }
}