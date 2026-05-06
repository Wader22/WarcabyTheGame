public class Board {
    private final int SIZE = 8;
    private Piece[][] board;

    public Board() {
        board = new Piece[SIZE][SIZE];
        setupPieces();
    }

    private void setupPieces() {
        for (int row = 0; row < 3; row++) {
            for (int col = (row + 1) % 2; col < SIZE; col += 2) {
                board[row][col] = new Man(Piece.Color.BLACK);
            }
        }
        for (int row = 5; row < SIZE; row++) {
            for (int col = (row + 1) % 2; col < SIZE; col += 2) {
                board[row][col] = new Man(Piece.Color.WHITE);
            }
        }
    }

    public Piece getPiece(int row, int col) {
        if (!isInBounds(row, col)) return null;
        return board[row][col];
    }

    public void setPiece(int row, int col, Piece piece) {
        if (isInBounds(row, col)) {
            board[row][col] = piece;
        }
    }

    public void removePiece(int row, int col) {
        if (isInBounds(row, col)) {
            board[row][col] = null;
        }
    }

    public boolean isInBounds(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
    }

    public static class MoveResult {
        public boolean moved;
        public boolean captured;

        public MoveResult(boolean moved, boolean captured) {
            this.moved = moved;
            this.captured = captured;
        }
    }
}
