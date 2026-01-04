import org.junit.Test;
import static org.junit.Assert.*;

public class ControllerHelpTest {

    @Test
    public void testIsItTheFugitivesTurnWhenFugitive() {
        GameModel game = new GameModel(5);
        boolean result = ControllerHelp.isItTheFugitivesTurn(game);
        assertTrue(result);
    }

    @Test
    public void testIsItTheFugitivesTurnWhenHunter() {
        GameModel game = new GameModel(5);
        game.moveTheFugitive(2, 3);
        boolean result = ControllerHelp.isItTheFugitivesTurn(game);
        assertFalse(result);
    }

    @Test
    public void testLetFugitiveMoveValid() {
        GameModel game = new GameModel(5);
        boolean moved = ControllerHelp.letFugitiveMove(game, 2, 3);
        assertTrue(moved);
        Position pos = game.getPosOfFugitive();
        assertEquals(2, pos.x);
        assertEquals(3, pos.y);
    }

    @Test
    public void testLetFugitiveMoveInvalid() {
        GameModel game = new GameModel(5);
        boolean moved = ControllerHelp.letFugitiveMove(game, 4, 4);
        assertFalse(moved);
        Position pos = game.getPosOfFugitive();
        assertEquals(2, pos.x);
        assertEquals(2, pos.y);
    }

    @Test
    public void testLetHunterMoveSelectsHunter() {
        GameModel game = new GameModel(5);
        game.moveTheFugitive(2, 3);
        boolean result = ControllerHelp.letHunterMove(game, 0, 0);
        assertFalse(result);
        assertNotNull(game.getSelectedHunterPosition());
    }

    @Test
    public void testLetHunterMoveExecutesMove() {
        GameModel game = new GameModel(5);
        game.moveTheFugitive(2, 3);
        game.selectHunter(0, 0);
        boolean moved = ControllerHelp.letHunterMove(game, 1, 0);
        assertTrue(moved);
        assertNull(game.getSelectedHunterPosition());
    }
}
