import org.junit.Test;
import javax.swing.*;
import static org.junit.Assert.*;

public class ManageTheGameTest {

    @Test
    public void testControllerCreation() {
        GameModel model = new GameModel(3);
        GameViewGUI view = new GameViewGUI(model);
        JFrame frame = new JFrame();
        ManageTheGame controller = new ManageTheGame(model, view, frame);
        assertNotNull(controller);
    }

    @Test
    public void testButtonsHaveListenersAttached() {
        GameModel model = new GameModel(3);
        GameViewGUI view = new GameViewGUI(model);
        JFrame frame = new JFrame();
        ManageTheGame controller = new ManageTheGame(model, view, frame);
        
        JButton[][] buttons = view.getBoardButtons();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                assertTrue(buttons[i][j].getActionListeners().length > 0);
            }
        }
    }

    @Test
    public void testFugitiveMoveUpdatesBoard() {
        GameModel model = new GameModel(3);
        GameViewGUI view = new GameViewGUI(model);
        JFrame frame = new JFrame();
        ManageTheGame controller = new ManageTheGame(model, view, frame);
        
        Position oldPos = model.getPosOfFugitive();
        // For 3x3 board, fugitive starts at (1,1). Click adjacent cell (1,0)
        JButton targetButton = view.getBoardButtons()[1][0];
        
        // Simulate button click
        targetButton.doClick();
        
        Position newPos = model.getPosOfFugitive();
        assertEquals(1, newPos.x);
        assertEquals(0, newPos.y);
        // Verify position changed
        assertFalse(oldPos.x == newPos.x && oldPos.y == newPos.y);
    }

    @Test
    public void testHunterSelectionAndMove() {
        GameModel model = new GameModel(3);
        GameViewGUI view = new GameViewGUI(model);
        JFrame frame = new JFrame();
        ManageTheGame controller = new ManageTheGame(model, view, frame);
        
        // Move fugitive first to switch turns (fugitive at 1,1, move to 1,2)
        view.getBoardButtons()[1][2].doClick();
        
        // Now it's hunter's turn
        assertEquals(Player.HUNTER, model.getActivePlayer());
        
        // Select hunter at corner (0,0)
        view.getBoardButtons()[0][0].doClick();
        assertNotNull(model.getSelectedHunterPosition());
        
        // Move hunter to (0,1) - adjacent to (0,0) and not occupied
        view.getBoardButtons()[0][1].doClick();
        assertNull(model.getSelectedHunterPosition());
    }

    @Test
    public void testTurnAlternatesBetweenPlayers() {
        GameModel model = new GameModel(3);
        GameViewGUI view = new GameViewGUI(model);
        JFrame frame = new JFrame();
        ManageTheGame controller = new ManageTheGame(model, view, frame);
        
        assertEquals(Player.FUGITIVE, model.getActivePlayer());
        
        // Fugitive moves from (1,1) to (1,2)
        view.getBoardButtons()[1][2].doClick();
        assertEquals(Player.HUNTER, model.getActivePlayer());
        
        // Hunter selects at (0,0) and moves to (0,1)
        view.getBoardButtons()[0][0].doClick();
        view.getBoardButtons()[0][1].doClick();
        assertEquals(Player.FUGITIVE, model.getActivePlayer());
    }
}
