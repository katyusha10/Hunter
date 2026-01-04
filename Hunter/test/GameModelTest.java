import org.junit.Test;
import static org.junit.Assert.*;

public class GameModelTest {

    @Test
    public void testInitialSetup() {
        GameModel game = new GameModel(5);
        assertEquals(5, game.getBoardDimension());
        assertEquals(20, game.maxTurnCount());
        assertEquals(Player.FUGITIVE, game.getActivePlayer());
        assertEquals(0, game.getCurrentTurnNumber());
        assertFalse(game.isGameOver());
    }

    @Test
    public void testFugitiveStartsInCenter() {
        GameModel game = new GameModel(5);
        Position fugitive = game.getPosOfFugitive();
        assertEquals(2, fugitive.x);
        assertEquals(2, fugitive.y);
    }

    @Test
    public void testHuntersInCorners() {
        GameModel game = new GameModel(5);
        assertEquals(4, game.getHunterPositions().size());
        
        boolean hasTopLeft = false;
        boolean hasTopRight = false;
        boolean hasBottomLeft = false;
        boolean hasBottomRight = false;
        
        for (Position p : game.getHunterPositions()) {
            if (p.x == 0 && p.y == 0) hasTopLeft = true;
            if (p.x == 0 && p.y == 4) hasTopRight = true;
            if (p.x == 4 && p.y == 0) hasBottomLeft = true;
            if (p.x == 4 && p.y == 4) hasBottomRight = true;
        }
        
        assertTrue(hasTopLeft && hasTopRight && hasBottomLeft && hasBottomRight);
    }

    @Test
    public void testValidFugitiveMove() {
        GameModel game = new GameModel(5);
        assertTrue(game.moveTheFugitive(2, 3));
        Position pos = game.getPosOfFugitive();
        assertEquals(2, pos.x);
        assertEquals(3, pos.y);
        assertEquals(Player.HUNTER, game.getActivePlayer());
        assertEquals(1, game.getCurrentTurnNumber());
    }

    @Test
    public void testInvalidFugitiveMoveMoreThanOneStep() {
        GameModel game = new GameModel(5);
        assertFalse(game.moveTheFugitive(2, 4));
        Position pos = game.getPosOfFugitive();
        assertEquals(2, pos.x);
        assertEquals(2, pos.y);
    }

    @Test
    public void testFugitiveCantMoveToOccupiedPosition() {
        GameModel game = new GameModel(3);
        assertFalse(game.moveTheFugitive(0, 0));
    }

    @Test
    public void testSelectHunter() {
        GameModel game = new GameModel(5);
        game.moveTheFugitive(2, 3);
        assertTrue(game.selectHunter(0, 0));
        Position selected = game.getSelectedHunterPosition();
        assertEquals(0, selected.x);
        assertEquals(0, selected.y);
    }

    @Test
    public void testValidHunterMove() {
        GameModel game = new GameModel(5);
        game.moveTheFugitive(2, 3);
        game.selectHunter(0, 0);
        assertTrue(game.moveHunter(1, 0));
        assertEquals(Player.FUGITIVE, game.getActivePlayer());
    }

    @Test
    public void testCantMoveHunterWithoutSelection() {
        GameModel game = new GameModel(5);
        game.moveTheFugitive(2, 3);
        assertFalse(game.moveHunter(1, 0));
    }

    @Test
    public void testGameEndsWhenMaxTurnsReached() {
        GameModel game = new GameModel(3); // max 12 turns
        
        // Fugitive starts at (1,1), do 6 rounds = 12 moves
        // Round 1: Fugitive to (0,1), Hunter (0,0) to (1,0)
        game.moveTheFugitive(0, 1);
        game.selectHunter(0, 0);
        game.moveHunter(1, 0);
        
        // Round 2: Fugitive to (1,1), Hunter (1,0) to (0,0)
        game.moveTheFugitive(1, 1);
        game.selectHunter(1, 0);
        game.moveHunter(0, 0);
        
        // Round 3: Fugitive to (2,1), Hunter (0,0) to (1,0)
        game.moveTheFugitive(2, 1);
        game.selectHunter(0, 0);
        game.moveHunter(1, 0);
        
        // Round 4: Fugitive to (1,1), Hunter (1,0) to (0,0)
        game.moveTheFugitive(1, 1);
        game.selectHunter(1, 0);
        game.moveHunter(0, 0);
        
        // Round 5: Fugitive to (0,1), Hunter (0,0) to (1,0)
        game.moveTheFugitive(0, 1);
        game.selectHunter(0, 0);
        game.moveHunter(1, 0);
        
        // Round 6: Fugitive to (1,1), Hunter (1,0) to (0,0)
        game.moveTheFugitive(1, 1);
        game.selectHunter(1, 0);
        game.moveHunter(0, 0);
        
        assertTrue(game.isGameOver());
        assertEquals(12, game.getCurrentTurnNumber());
    }

    @Test
    public void testWinnerMessageWhenFugitiveWins() {
        GameModel game = new GameModel(3);
        
        // Same sequence as above
        game.moveTheFugitive(0, 1);
        game.selectHunter(0, 0);
        game.moveHunter(1, 0);
        
        game.moveTheFugitive(1, 1);
        game.selectHunter(1, 0);
        game.moveHunter(0, 0);
        
        game.moveTheFugitive(2, 1);
        game.selectHunter(0, 0);
        game.moveHunter(1, 0);
        
        game.moveTheFugitive(1, 1);
        game.selectHunter(1, 0);
        game.moveHunter(0, 0);
        
        game.moveTheFugitive(0, 1);
        game.selectHunter(0, 0);
        game.moveHunter(1, 0);
        
        game.moveTheFugitive(1, 1);
        game.selectHunter(1, 0);
        game.moveHunter(0, 0);
        
        assertTrue(game.isGameOver());
        String message = game.getWinnerMessage();
        assertNotNull(message);
    }

    @Test
    public void testWinnerMessageReturnsNullWhenGameNotOver() {
        GameModel game = new GameModel(5);
        assertNull(game.getWinnerMessage());
    }
}
