import javax.swing.*;
import java.awt.*;

public class ManageTheGame {

    private GameViewGUI gameView;
    private GameModel gameModel;
    private final JFrame parentWindow;

    /**
     * Creates the game controller and connects the model and view.
     * Sets up all event listeners for button clicks.
     * @param gameModel the game logic
     * @param gameView the game display
     * @param parentWindow the main window
     */
    public ManageTheGame(GameModel gameModel, GameViewGUI gameView, JFrame parentWindow) {
        this.gameModel = gameModel;
        this.gameView = gameView;
        this.parentWindow = parentWindow;

        attachListeners();
    }

   
    /**
     * Attaches click listeners to all board buttons.
     * Called during initialization.
     */
    private void attachListeners() {
        int boardDimension = gameModel.getBoardDimension();

        for (int rowIndex = 0; rowIndex < boardDimension; rowIndex++) {
            for (int columnIndex = 0; columnIndex < boardDimension; columnIndex++) {
                addCellListener(rowIndex, columnIndex);
            }
        }
    }

    /**
     * Adds a click listener to a specific cell button.
     * @param rowIndex row position of the button
     * @param columnIndex column position of the button
     */
    private void addCellListener(int rowIndex, int columnIndex) {
        JButton cellButton = gameView.getBoardButtons()[rowIndex][columnIndex];
        cellButton.addActionListener(event -> cellClick(rowIndex, columnIndex));
    }

   /**
    * Handles what happens when a player clicks on a cell.
    * Moves fugitive or selects/moves hunter depending on whose turn it is.
    * @param row row that was clicked
    * @param col column that was clicked
    */
   private void cellClick(int row, int col) {
    boolean isFugitive = ControllerHelp.isItTheFugitivesTurn(gameModel);
    if (isFugitive) ControllerHelp.letFugitiveMove(gameModel, row, col);
    else ControllerHelp.letHunterMove(gameModel, row, col);
    
    gameView.updateBoard();
    if (gameModel.isGameOver()) endGame();
}

   /**
    * Handles the end of game.
    * Shows winner message and automatically starts a new game.
    */
   private void endGame() {
    JOptionPane.showMessageDialog(parentWindow, gameModel.getWinnerMessage(), 
        "Game is over :D", JOptionPane.INFORMATION_MESSAGE);
    
    Container parent = gameView.getParent();
    parent.remove(gameView);
    
    int size = gameModel.getBoardDimension();
    gameModel = new GameModel(size);
    gameView = new GameViewGUI(gameModel);
    
    parent.add(gameView);
    attachListeners();
    gameView.revalidate();
    gameView.repaint();
}
}