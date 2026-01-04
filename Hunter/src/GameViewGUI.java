import javax.swing.*;
import java.awt.*;
import java.awt.Toolkit;

public class GameViewGUI extends JPanel {

    private static final int CELL_SIZE = 80;

    private static final Color main_bg = new Color(255, 245, 252);
    private static final Color status_bg = new Color(255, 225, 245);
    private static final Color board_bg = new Color(255, 210, 230);
    private static final Color cell_bg = new Color(255, 230, 240);
    private static final Color status_fg = new Color(170, 60, 120);
    private static final Color cell_border = new Color(230, 170, 200);
    private static final Color fugitive_bg = new Color(190, 235, 210);
    private static final Color fugitive_fg = new Color(40, 100, 70);
    private static final Color hunter_bg = new Color(255, 140, 180);
    private static final Color selected_bg = new Color(210, 180, 255);

    private final GameModel gameModel;
    private final JButton[][] gameBoardButtons;
    private final JLabel statusTextLabel;

        /**
 * Builds the game view, initializing the board and status display.
 * Sets up all UI components and shows the initial game state.
 * @param gamemodel the model to display
 */

        public GameViewGUI(GameModel gamemodel) {
          this.gameModel = gamemodel;
          setLayout(new BorderLayout());
          setBackground(main_bg);
          statusTextLabel = new JLabel();
          gameBoardButtons = createButtonsForBoard();
          add(createStatusPanel(), BorderLayout.NORTH);
          add(createPanelForBoard(gameBoardButtons), BorderLayout.CENTER);
          updateBoard();
      }

    /**
 * Creates the status panel displaying the current turn and round.
 * @return the status panel
 */

    private JPanel createStatusPanel() {
    JPanel status = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 6));
    status.setBackground(status_bg);
    
    statusTextLabel.setFont(new Font("Century Gothic", Font.BOLD, 14));
    statusTextLabel.setForeground(status_fg);
    status.add(statusTextLabel);
    
    return status;
}

    /**
 * Creates all buttons for the game board grid, one per cell.
 * @return a 2D array of board buttons
 */

    private JButton[][] createButtonsForBoard() {
        int boardDimension = gameModel.getBoardDimension();
        JButton[][] boardButtons = new JButton[boardDimension][boardDimension];

        for (int rowIndex = 0; rowIndex < boardDimension; rowIndex++) {
            for (int columnIndex = 0; columnIndex < boardDimension; columnIndex++) {
                JButton cellButton = new JButton();
                cellButton.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                cellButton.setFont(new Font("Segoe UI", Font.BOLD, 24));
                cellButton.setFocusPainted(false);
                cellButton.setBorder(BorderFactory.createLineBorder(cell_border, 1));
                cellButton.setBackground(cell_bg);
                boardButtons[rowIndex][columnIndex] = cellButton;
            }
        }
        return boardButtons;
    }

    /**
 * Creates the panel that arranges all board buttons in a grid.
 * @param boardButtons the buttons to include
 * @return the board panel
 */

    private JPanel createPanelForBoard(JButton[][] boardButtons) {
        int boardDimension = boardButtons.length;
        JPanel boardPanel = new JPanel(new GridLayout(boardDimension, boardDimension, 2, 2));
        boardPanel.setBackground(board_bg);

        for (JButton[] buttonRow : boardButtons) {
            for (JButton cellButton : buttonRow) {
                boardPanel.add(cellButton);
            }
        }
        return boardPanel;
    }

   /**
 * Refreshes the board display to reflect the current game state,
 * marking fugitive (F), hunters (H), and the selected hunter,
 * and disabling buttons if the game is over.
 */

    public void updateBoard() {
        int boardDimension = gameModel.getBoardDimension();

        for (int rowIndex = 0; rowIndex < boardDimension; rowIndex++) {
            for (int columnIndex = 0; columnIndex < boardDimension; columnIndex++) {
                JButton cellButton = gameBoardButtons[rowIndex][columnIndex];
                cellButton.setText("");
                cellButton.setBackground(cell_bg);
                cellButton.setEnabled(!gameModel.isGameOver());
            }
        }

        // Fugitive
        Position fugitivePosition = gameModel.getPosOfFugitive();
        JButton fugitiveButton = gameBoardButtons[fugitivePosition.x][fugitivePosition.y];
        fugitiveButton.setText("F");
        fugitiveButton.setBackground(fugitive_bg);
        fugitiveButton.setForeground(fugitive_fg);

        // Hunters
        for (Position hunterPosition : gameModel.getHunterPositions()) {
            JButton hunterButton = gameBoardButtons[hunterPosition.x][hunterPosition.y];
            hunterButton.setText("H");
            hunterButton.setBackground(hunter_bg);
            hunterButton.setForeground(Color.WHITE);
        }

        // Selected hunter
        Position selectedHunterPosition = gameModel.getSelectedHunterPosition();
        if (selectedHunterPosition != null) {
            JButton selectedButton = gameBoardButtons[selectedHunterPosition.x][selectedHunterPosition.y];
            selectedButton.setBackground(selected_bg);
        }

        updateStatus();
    }

    /**
 * Updates the status text showing the active player and round number.
 */

    public void updateStatus() {
        String activePlayerText = (gameModel.getActivePlayer() == Player.FUGITIVE)
                ? "Fugitive's turn "
                : "Hunters' turn ";

        statusTextLabel.setText(String.format(
                "Round: %d/%d  |  %s",
                gameModel.getCurrentTurnNumber(),
                gameModel.maxTurnCount(),
                activePlayerText
        ));
    }

    public JButton[][] getBoardButtons() {
        return gameBoardButtons;
    }

    
}