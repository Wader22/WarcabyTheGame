public class King extends Piece {
    public King(Color color) {
        super(color);
    }

    @Override
    public Board.MoveResult move(Board board, int fromRow, int fromCol, int toRow, int toCol,
                                 boolean isMultiCapture, boolean firstCaptureMade) {
        if (board.getPiece(toRow, toCol) != null) {
            return new Board.MoveResult(false, false); // pole zajęte
        }

        int dRow = toRow - fromRow;
        int dCol = toCol - fromCol;

        if (Math.abs(dRow) != Math.abs(dCol)) {
            return new Board.MoveResult(false, false);
        }

        int stepRow = Integer.signum(dRow);
        int stepCol = Integer.signum(dCol);
        int r = fromRow + stepRow;
        int c = fromCol + stepCol;

        boolean hasCaptured = false;
        int capturedRow = -1, capturedCol = -1;

        while (r != toRow && c != toCol) {
            Piece p = board.getPiece(r, c);
            if (p != null) {
                if (p.getColor() == getColor() || hasCaptured) {
                    return new Board.MoveResult(false, false);
                }
                hasCaptured = true;
                capturedRow = r;
                capturedCol = c;
            }
            r += stepRow;
            c += stepCol;
        }

        if (hasCaptured) {
            board.removePiece(capturedRow, capturedCol);
            return new Board.MoveResult(true, true);
        } else if (!isMultiCapture) {
            return new Board.MoveResult(true, false);
        }

        return new Board.MoveResult(false, false);
    }

    @Override
    public boolean canCapture(Board board, int row, int col) {
        int[] directions = {-1, 1};
        for (int dr : directions) {
            for (int dc : directions) {
                int r = row + dr;
                int c = col + dc;

                while (board.isInBounds(r + dr, c + dc)) {
                    Piece midPiece = board.getPiece(r, c);
                    if (midPiece != null && midPiece.getColor() != getColor()
                            && board.getPiece(r + dr, c + dc) == null) {
                        return true;
                    }
                    if (midPiece != null) break;
                    r += dr;
                    c += dc;
                }
            }
        }
        return false;
    }
}
