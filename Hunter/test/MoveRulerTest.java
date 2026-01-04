import org.junit.Test;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.*;

public class MoveRulerTest {

    @Test
    public void testValidMoveOneStepRight() {
        MoveRuler ruler = new MoveRuler(5);
        Position from = new Position(2, 2);
        Position to = new Position(3, 2);
        assertTrue(ruler.isValidMove(from, to));
    }

    @Test
    public void testValidMoveOneStepLeft() {
        MoveRuler ruler = new MoveRuler(5);
        Position from = new Position(2, 2);
        Position to = new Position(1, 2);
        assertTrue(ruler.isValidMove(from, to));
    }

    @Test
    public void testValidMoveOneStepDown() {
        MoveRuler ruler = new MoveRuler(5);
        Position from = new Position(2, 2);
        Position to = new Position(2, 3);
        assertTrue(ruler.isValidMove(from, to));
    }

    @Test
    public void testValidMoveOneStepUp() {
        MoveRuler ruler = new MoveRuler(5);
        Position from = new Position(2, 2);
        Position to = new Position(2, 1);
        assertTrue(ruler.isValidMove(from, to));
    }

    @Test
    public void testInvalidMoveDiagonal() {
        MoveRuler ruler = new MoveRuler(5);
        Position from = new Position(2, 2);
        Position to = new Position(3, 3);
        assertFalse(ruler.isValidMove(from, to));
    }

    @Test
    public void testInvalidMoveTwoSteps() {
        MoveRuler ruler = new MoveRuler(5);
        Position from = new Position(2, 2);
        Position to = new Position(4, 2);
        assertFalse(ruler.isValidMove(from, to));
    }

    @Test
    public void testInvalidMoveStayInPlace() {
        MoveRuler ruler = new MoveRuler(5);
        Position from = new Position(2, 2);
        Position to = new Position(2, 2);
        assertFalse(ruler.isValidMove(from, to));
    }

    @Test
    public void testIsOccupiedByFugitive() {
        MoveRuler ruler = new MoveRuler(5);
        Position fugitive = new Position(2, 2);
        Position target = new Position(2, 2);
        List<Position> hunters = new ArrayList<>();
        hunters.add(new Position(0, 0));
        
        assertTrue(ruler.isOccupied(target, fugitive, hunters));
    }

    @Test
    public void testIsOccupiedByHunter() {
        MoveRuler ruler = new MoveRuler(5);
        Position fugitive = new Position(2, 2);
        Position target = new Position(3, 3);
        List<Position> hunters = new ArrayList<>();
        hunters.add(new Position(3, 3));
        hunters.add(new Position(4, 4));
        
        assertTrue(ruler.isOccupied(target, fugitive, hunters));
    }

    @Test
    public void testIsNotOccupied() {
        MoveRuler ruler = new MoveRuler(5);
        Position fugitive = new Position(2, 2);
        Position target = new Position(3, 3);
        List<Position> hunters = new ArrayList<>();
        hunters.add(new Position(0, 0));
        
        assertFalse(ruler.isOccupied(target, fugitive, hunters));
    }

    @Test
    public void testFugitiveCanMoveWhenNotSurrounded() {
        MoveRuler ruler = new MoveRuler(5);
        Position fugitive = new Position(2, 2);
        List<Position> hunters = new ArrayList<>();
        hunters.add(new Position(0, 0));
        
        assertTrue(ruler.canFugitiveMove(fugitive, hunters));
    }

    @Test
    public void testFugitiveCantMoveWhenSurrounded() {
        MoveRuler ruler = new MoveRuler(5);
        Position fugitive = new Position(2, 2);
        List<Position> hunters = new ArrayList<>();
        hunters.add(new Position(2, 1));
        hunters.add(new Position(2, 3));
        hunters.add(new Position(1, 2));
        hunters.add(new Position(3, 2));
        
        assertFalse(ruler.canFugitiveMove(fugitive, hunters));
    }

    @Test
    public void testFugitiveCanMoveWhenPartiallyBlocked() {
        MoveRuler ruler = new MoveRuler(5);
        Position fugitive = new Position(2, 2);
        List<Position> hunters = new ArrayList<>();
        hunters.add(new Position(2, 1));
        hunters.add(new Position(1, 2));
        
        assertTrue(ruler.canFugitiveMove(fugitive, hunters));
    }
}
