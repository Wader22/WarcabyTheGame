public interface Promotable {
    boolean shouldPromote(int row);
    Piece promote();
}
