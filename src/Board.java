public class Board {
    private final char[][] grid;
    private final int size;

    private Board(BoardBuilder builder) {
        this.size = builder.size;
        this.grid = new char[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = ' ';
            }
        }
    }

    public boolean isCellEmpty(int row, int col) {
        return grid[row][col] == ' ';
    }

    public int getSize() {
        return size;
    }

    public static class BoardBuilder {
        private int size = 3;

        public BoardBuilder withSize(int size) {
            if (size < 3) {
                throw new IllegalArgumentException("Размер поля не может быть меньше 3");
            }
            this.size = size;
            return this;
        }

        public Board build() {
            return new Board(this);
        }
    }
}