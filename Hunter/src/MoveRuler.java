import java.util.List;

public class MoveRuler {

    private final int boardSize;

    /**
     * Creates a movement validator for the given board size.
     * @param boardSize size of the game board
     */
    public MoveRuler(int boardSize) {
        this.boardSize = boardSize;
    }

    /**
     * Checks if a move is valid (exactly 1 step horizontally or vertically).
     * Uses Manhattan distance to check if move is exactly 1 step.
     * @param from starting position
     * @param to target position
     * @return true if move is exactly 1 step, false otherwise
     */
    public boolean isValidMove(Position from, Position to) {
        return Math.abs(from.x - to.x) + Math.abs(from.y - to.y) == 1;
    }

   /**
    * Checks if a position is occupied by the fugitive or any hunter.
    * @param targetPosition position to check
    * @param fugitive fugitive's current position
    * @param hunters list of all hunter positions
    * @return true if position is occupied, false if empty
    */
   public boolean isOccupied(Position targetPosition, Position fugitive, List<Position> hunters) {
    return fugitive.equals(targetPosition) || hunters.contains(targetPosition);
     }

   /**
    * Checks if the fugitive can move in any direction.
    * Tests all 4 adjacent positions (up, down, left, right).
    * @param fugitive fugitive's current position
    * @param hunters list of all hunter positions
    * @return true if fugitive has at least one valid move, false if surrounded
    */
   public boolean canFugitiveMove(Position fugitive, List<Position> hunters) {
    int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    for (int[] direction : directions) {
        if (movevalidator(fugitive, direction, hunters)) {
            return true;
        }
    }
    return false;
}

    /**
     * Validates if moving in a specific direction is possible.
     * Checks if new position is within bounds and not occupied.
     * @param from starting position
     * @param direction direction to move 
     * @param hunters list of hunter positions
     * @return true if move is valid, false otherwise
     */
    private boolean movevalidator(Position from, int[] direction, List<Position> hunters) {
    Position next = new Position(from.x + direction[0], from.y + direction[1]);
    return !isOutOfBounds(next) && !isOccupied(next, from, hunters);
}

    /**
     * Checks if a position is outside the board boundaries.
     * @param position position to check
     * @return true if position is out of bounds, false if valid
     */
    private boolean isOutOfBounds(Position position) {
        return position.x < 0 || position.x >= boardSize ||
               position.y < 0 || position.y >= boardSize;
    }
}