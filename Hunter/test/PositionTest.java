import org.junit.Test;
import static org.junit.Assert.*;

public class PositionTest {

    @Test
    public void testPositionCreation() {
        Position pos = new Position(3, 5);
        assertEquals(3, pos.x);
        assertEquals(5, pos.y);
    }

    @Test
    public void testAddMethodPositive() {
        Position pos = new Position(2, 3);
        Position result = pos.add(1, 2);
        assertEquals(3, result.x);
        assertEquals(5, result.y);
    }

    @Test
    public void testAddMethodNegative() {
        Position pos = new Position(2, 3);
        Position result = pos.add(-1, -1);
        assertEquals(1, result.x);
        assertEquals(2, result.y);
    }

    @Test
    public void testDistanceSamePosition() {
        Position pos1 = new Position(2, 3);
        Position pos2 = new Position(2, 3);
        assertEquals(0, pos1.distance(pos2));
    }

    @Test
    public void testDistanceHorizontal() {
        Position pos1 = new Position(2, 3);
        Position pos2 = new Position(5, 3);
        assertEquals(3, pos1.distance(pos2));
    }

    @Test
    public void testDistanceVertical() {
        Position pos1 = new Position(2, 3);
        Position pos2 = new Position(2, 7);
        assertEquals(4, pos1.distance(pos2));
    }

    @Test
    public void testDistanceManhattan() {
        Position pos1 = new Position(1, 1);
        Position pos2 = new Position(4, 5);
        assertEquals(7, pos1.distance(pos2));
    }

    @Test
    public void testEqualsSameObject() {
        Position pos = new Position(2, 3);
        assertTrue(pos.equals(pos));
    }

    @Test
    public void testEqualsSameValues() {
        Position pos1 = new Position(2, 3);
        Position pos2 = new Position(2, 3);
        assertTrue(pos1.equals(pos2));
    }

    @Test
    public void testEqualsDifferentValues() {
        Position pos1 = new Position(2, 3);
        Position pos2 = new Position(2, 4);
        assertFalse(pos1.equals(pos2));
    }

    @Test
    public void testEqualsNull() {
        Position pos = new Position(2, 3);
        assertFalse(pos.equals(null));
    }

    @Test
    public void testHashCodeConsistent() {
        Position pos1 = new Position(2, 3);
        Position pos2 = new Position(2, 3);
        assertEquals(pos1.hashCode(), pos2.hashCode());
    }
}
