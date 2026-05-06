public class Game {
    private Board board;
    private Piece.Color currentPlayer;
    private int selectedRow = -1, selectedCol = -1;
    private boolean isMultiCapture = false;

    public Game() {
        board = new Board();
        currentPlayer = Piece.Color.WHITE;
    }

    public Board getBoard() {
        return board;
    }

    public Piece.Color getCurrentPlayer() {
        return currentPlayer;
    }

    public int getSelectedRow() {
        return selectedRow;
    }

    public int getSelectedCol() {
        return selectedCol;
    }

    public boolean isPieceSelected() {
        return selectedRow != -1;
    }

    public void reset() {
        board = new Board();
        currentPlayer = Piece.Color.WHITE;
        selectedRow = -1;
        selectedCol = -1;
        isMultiCapture = false;
    }

    public void handleClick(int row, int col) throws InvalidSelectionException {
        if (!board.isInBounds(row, col)) {
            throw new InvalidSelectionException("Kliknięto poza planszą.");
        }

        if (!isPieceSelected()) {
            Piece piece = board.getPiece(row, col);
            if (piece != null && piece.getColor() == currentPlayer) {
                selectedRow = row;
                selectedCol = col;
            } else {
                throw new InvalidSelectionException("Nie możesz zaznaczyć tego pola.");
            }
        } else {
            if (row == selectedRow && col == selectedCol) {
                clearSelection(); // odznaczenie
                return;
            }

            Piece piece = board.getPiece(selectedRow, selectedCol);
            if (piece == null) {
                clearSelection();
                throw new InvalidSelectionException("Wybrany pionek nie istnieje.");
            }

            Board.MoveResult result = piece.move(board, selectedRow, selectedCol, row, col, isMultiCapture, isMultiCapture);
            if (result.moved) {
                board.setPiece(row, col, piece);
                board.setPiece(selectedRow, selectedCol, null);

                if (piece instanceof Promotable promotable && promotable.shouldPromote(row)) {
                    board.setPiece(row, col, promotable.promote());
                }

                if (result.captured && board.getPiece(row, col).canCapture(board, row, col)) {
                    selectedRow = row;
                    selectedCol = col;
                    isMultiCapture = true;
                } else {
                    switchPlayer();
                    clearSelection();
                }
            } else {
                clearSelection();
                throw new InvalidSelectionException("Nieprawidłowy ruch.");
            }
        }
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == Piece.Color.WHITE) ? Piece.Color.BLACK : Piece.Color.WHITE;
        isMultiCapture = false;
    }

    private void clearSelection() {
        selectedRow = -1;
        selectedCol = -1;
    }
}
