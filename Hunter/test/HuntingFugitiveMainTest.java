import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests for HuntingFugitiveMain - focuses on game setup and configuration
 */
public class HuntingFugitiveMainTest {

    @Test
    public void testMainClassExists() {
        // Verify the main class exists
        try {
            Class<?> mainClass = Class.forName("HuntingFugitiveMain");
            assertNotNull(mainClass);
        } catch (ClassNotFoundException e) {
            fail("HuntingFugitiveMain class not found");
        }
    }

    @Test
    public void testMainMethodExists() {
        // Verify main method exists with correct signature
        try {
            Class<?> mainClass = Class.forName("HuntingFugitiveMain");
            mainClass.getDeclaredMethod("main", String[].class);
            assertTrue(true);
        } catch (ClassNotFoundException e) {
            fail("HuntingFugitiveMain class not found");
        } catch (NoSuchMethodException e) {
            fail("main method not found");
        }
    }

    @Test
    public void testSmallBoardConfiguration() {
        // Test 3x3 board setup
        GameModel model = new GameModel(3);
        assertEquals(3, model.getBoardDimension());
        assertEquals(12, model.maxTurnCount());
        assertEquals(Player.FUGITIVE, model.getActivePlayer());
    }

    @Test
    public void testMediumBoardConfiguration() {
        // Test 5x5 board setup
        GameModel model = new GameModel(5);
        assertEquals(5, model.getBoardDimension());
        assertEquals(20, model.maxTurnCount());
        assertEquals(Player.FUGITIVE, model.getActivePlayer());
    }

    @Test
    public void testLargeBoardConfiguration() {
        // Test 7x7 board setup
        GameModel model = new GameModel(7);
        assertEquals(7, model.getBoardDimension());
        assertEquals(28, model.maxTurnCount());
        assertEquals(Player.FUGITIVE, model.getActivePlayer());
    }

    @Test
    public void testBoardSizeOptions() {
        // Test all valid board sizes
        int[] boardSizes = {3, 5, 7};
        
        for (int size : boardSizes) {
            GameModel model = new GameModel(size);
            assertEquals(size, model.getBoardDimension());
            assertEquals(4 * size, model.maxTurnCount());
            assertFalse(model.isGameOver());
        }
    }

    @Test
    public void testGameInitialization() {
        // Test game starts with correct initial state
        GameModel model = new GameModel(5);
        
        assertFalse(model.isGameOver());
        assertEquals(0, model.getCurrentTurnNumber());
        assertEquals(Player.FUGITIVE, model.getActivePlayer());
        assertNotNull(model.getPosOfFugitive());
        assertEquals(4, model.getHunterPositions().size());
    }

    @Test
    public void testNewGameReset() {
        // Test that creating new model resets state
        GameModel model1 = new GameModel(3);
        model1.moveTheFugitive(1, 0); // Valid move: (1,1) → (1,0)
        
        GameModel model2 = new GameModel(3);
        
        assertEquals(0, model2.getCurrentTurnNumber());
        assertEquals(Player.FUGITIVE, model2.getActivePlayer());
        
        // model1 fugitive is at (1,0), model2 fugitive is at (1,1) - they're different!
        Position pos1 = model1.getPosOfFugitive();
        Position pos2 = model2.getPosOfFugitive();
        assertFalse(pos1.x == pos2.x && pos1.y == pos2.y);
    }
}