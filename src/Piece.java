public abstract class Piece {
    public enum Color { WHITE, BLACK }

    private final Color color;

    public Piece(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public abstract Board.MoveResult move(Board board, int fromRow, int fromCol, int toRow, int toCol,
                                          boolean isMultiCapture, boolean firstCaptureMade);

    public abstract boolean canCapture(Board board, int row, int col);
}
