import java.util.Objects;

public class Position {
    int x, y;
    
    /**
     * Creates a new position with given coordinates.
     * @param x x coordinate (row)
     * @param y y coordinate (column)
     */
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Creates a new position by adding offsets to this position.
     * @param dx amount to add to x
     * @param dy amount to add to y
     * @return new position with added offsets
     */
    public Position add(int dx, int dy) {
        return new Position(x + dx, y + dy);
    }
    
    /**
     * Calculates the Manhattan distance to another position.
     * Manhattan distance = |x1-x2| + |y1-y2|
     * @param p the other position
     * @return distance in steps
     */
    public int distance(Position p) {
        return Math.abs(x - p.x) + Math.abs(y - p.y);
    }
    
    /**
     * Checks if this position is equal to another object.
     * Two positions are equal only if they have the same x and y coordinates.
     * @param obj object to compare with
     * @return true if positions are equal
     */
    @Override
    public boolean equals(Object obj) {
        return this == obj || (obj instanceof Position other && x == other.x && y == other.y);
    }
    
    /**
     * Generating a hash code for this position.
     * We used this for storing positions in collections like HashSet or HashMap.
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
    
}