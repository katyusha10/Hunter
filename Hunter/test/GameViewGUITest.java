import org.junit.Test;
import javax.swing.*;
import static org.junit.Assert.*;

public class GameViewGUITest {

    @Test
    public void testGameViewCreation() {
        GameModel model = new GameModel(3);
        GameViewGUI view = new GameViewGUI(model);
        assertNotNull(view);
        assertNotNull(view.getBoardButtons());
    }

    @Test
    public void testBoardButtonsInitialized() {
        GameModel model = new GameModel(5);
        GameViewGUI view = new GameViewGUI(model);
        JButton[][] buttons = view.getBoardButtons();
        
        assertEquals(5, buttons.length);
        assertEquals(5, buttons[0].length);
        
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                assertNotNull(buttons[i][j]);
            }
        }
    }

    @Test
    public void testBoardButtonsEnabledWhenGameActive() {
        GameModel model = new GameModel(3);
        GameViewGUI view = new GameViewGUI(model);
        JButton[][] buttons = view.getBoardButtons();
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                assertTrue(buttons[i][j].isEnabled());
            }
        }
    }

    @Test
    public void testUpdateBoardSetsFugitivePosition() {
        GameModel model = new GameModel(3);
        GameViewGUI view = new GameViewGUI(model);
        JButton[][] buttons = view.getBoardButtons();
        
        Position fugitive = model.getPosOfFugitive();
        assertEquals("F", buttons[fugitive.x][fugitive.y].getText());
    }

    @Test
    public void testUpdateBoardSetsHunterPositions() {
        GameModel model = new GameModel(3);
        GameViewGUI view = new GameViewGUI(model);
        JButton[][] buttons = view.getBoardButtons();
        
        for (Position hunter : model.getHunterPositions()) {
            assertEquals("H", buttons[hunter.x][hunter.y].getText());
        }
    }

    @Test
    public void testUpdateBoardAfterMove() {
        GameModel model = new GameModel(3);
        GameViewGUI view = new GameViewGUI(model);
        
        // Fugitive starts at (1,1), move to (1,2)
        model.moveTheFugitive(1, 2);
        view.updateBoard();
        
        JButton[][] buttons = view.getBoardButtons();
        // New position should have F
        assertEquals("F", buttons[1][2].getText());
        // Old position (1,1) should be empty
        assertEquals("", buttons[1][1].getText());
    }

    @Test
    public void testBoardButtonsDisabledWhenGameOver() {
        GameModel model = new GameModel(3);
        GameViewGUI view = new GameViewGUI(model);
        
        // Play 6 rounds = 12 moves to end game
        model.moveTheFugitive(0, 1);
        model.selectHunter(0, 0);
        model.moveHunter(1, 0);
        
        model.moveTheFugitive(1, 1);
        model.selectHunter(1, 0);
        model.moveHunter(0, 0);
        
        model.moveTheFugitive(2, 1);
        model.selectHunter(0, 0);
        model.moveHunter(1, 0);
        
        model.moveTheFugitive(1, 1);
        model.selectHunter(1, 0);
        model.moveHunter(0, 0);
        
        model.moveTheFugitive(0, 1);
        model.selectHunter(0, 0);
        model.moveHunter(1, 0);
        
        model.moveTheFugitive(1, 1);
        model.selectHunter(1, 0);
        model.moveHunter(0, 0);
        
        view.updateBoard();
        JButton[][] buttons = view.getBoardButtons();
        
        // Check that all buttons are disabled
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                assertFalse(buttons[i][j].isEnabled());
            }
        }
    }
}
