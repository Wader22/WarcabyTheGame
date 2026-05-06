public class Man extends Piece implements Promotable {
    public Man(Color color) {
        super(color);
    }

    @Override
    public boolean shouldPromote(int row) {
        return (getColor() == Color.WHITE && row == 0) ||
                (getColor() == Color.BLACK && row == 7);
    }

    @Override
    public Piece promote() {
        return new King(getColor());
    }

    @Override
    public Board.MoveResult move(Board board, int fromRow, int fromCol, int toRow, int toCol,
                                 boolean isMultiCapture, boolean firstCaptureMade) {
        if (board.getPiece(toRow, toCol) != null) {
            return new Board.MoveResult(false, false); // pole zajęte
        }

        int dRow = toRow - fromRow;
        int dCol = toCol - fromCol;

        if (Math.abs(dRow) == 1 && Math.abs(dCol) == 1 && !isMultiCapture) {
            boolean isForward = (getColor() == Color.WHITE) ? dRow == -1 : dRow == 1;
            if (isForward) {
                return new Board.MoveResult(true, false);
            }
        } else if (Math.abs(dRow) == 2 && Math.abs(dCol) == 2) {
            int midRow = fromRow + dRow / 2;
            int midCol = fromCol + dCol / 2;
            Piece jumped = board.getPiece(midRow, midCol);
            if (jumped != null && jumped.getColor() != getColor()) {
                boolean isForwardJump = (getColor() == Color.WHITE) ? dRow == -2 : dRow == 2;
                boolean isBackwardJump = (getColor() == Color.WHITE) ? dRow == 2 : dRow == -2;
                if (isForwardJump || (isMultiCapture && firstCaptureMade && isBackwardJump)) {
                    board.removePiece(midRow, midCol);
                    return new Board.MoveResult(true, true);
                }
            }
        }
        return new Board.MoveResult(false, false);
    }

    @Override
    public boolean canCapture(Board board, int row, int col) {
        int[] dirs = {-1, 1};
        for (int dr : dirs) {
            for (int dc : dirs) {
                int midRow = row + dr;
                int midCol = col + dc;
                int destRow = row + 2 * dr;
                int destCol = col + 2 * dc;
                if (board.isInBounds(destRow, destCol) && board.getPiece(destRow, destCol) == null) {
                    Piece midPiece = board.getPiece(midRow, midCol);
                    if (midPiece != null && midPiece.getColor() != getColor()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
