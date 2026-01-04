import java.util.ArrayList;
import java.util.List;
//board initialization etc..
public class GameModel {

    private Position selectedHunterPosition;
    private final int boardDimension;
    private final int maximumTurnCount;
    private boolean isGameOver;
    private List<Position> hunterPositions;
    private int currentTurnNumber;
    private Position fugitivePosition;
    private Player activePlayer;
    private final MoveRuler movementValidator;

    /**
     * Here we create a new game with the board size that we need.
     * Sets up the board, places fugitive at center and hunters at corners.
     * @param boardDimension size of the board (3, 5, or 7)
     */
    public GameModel(int boardDimension) {
        this.boardDimension = boardDimension;
        this.maximumTurnCount = 4 * boardDimension;
        this.activePlayer = Player.FUGITIVE;
        this.currentTurnNumber = 0;
        this.isGameOver = false;
        this.movementValidator = new MoveRuler(boardDimension);
        gamePosInitialization();
    }

    /**
     * Initializes all starting positions on the board.
     */
    private void gamePosInitialization() {
        hunterShouldBeInCorner();
        fugitiveShouldBeInCenter();
        clearSelectedHunter();
    }

    /**
     * Places the fugitive at the center of the board.
     * Center is calculated as boardDimension / 2.
     */
    private void fugitiveShouldBeInCenter() {
        int c = boardDimension / 2;
        fugitivePosition = new Position(c, c);
    }

    /**
     * Places all 4 hunters at the corners of the board.
     
     */
    private void hunterShouldBeInCorner() {
        hunterPositions = new ArrayList<>();
        int lastIndex = boardDimension - 1;
        int[][] coordinatesOfCorner = {
                {0, 0}, {0, lastIndex},
                {lastIndex, 0}, {lastIndex, lastIndex}
        };
        for (int[] coordinate : coordinatesOfCorner) {
            hunterPositions.add(new Position(coordinate[0], coordinate[1]));
        }
    }

    /**
     * Clears the currently selected hunter.
     */
    private void clearSelectedHunter() {
        selectedHunterPosition = null;
    }

    /**
     * Attempts to move the fugitive to the target position.
     * Checks if move is valid and position is not occupied.
     * @param x target x coordinate
     * @param y target y coordinate
     * @return true if fugitive moved successfully, false otherwise
     */
    public boolean moveTheFugitive(int x, int y) {
        if (isGameOver || activePlayer != Player.FUGITIVE) {
            return false;
        }
        Position targetPosition = new Position(x, y);
        boolean isValidMove =
                movementValidator.isValidMove(fugitivePosition, targetPosition)
                        && !movementValidator.isOccupied(targetPosition, fugitivePosition, hunterPositions);
        if (isValidMove) {
            fugitivePosition = targetPosition;
            swithToNextPlayer();
        }
        return isValidMove;
    }

    /**
     * Selects a hunter for moving around in the game
     * @param x x coordinate of hunter to select
     * @param y y coordinate of hunter to select
     * @return true if hunter was found and selected
     */
    public boolean selectHunter(int x, int y) {
        if (isGameOver || activePlayer != Player.HUNTER) {
            return false;
        }
        for (Position hunterPosition : hunterPositions) {
            if (hunterPosition.x == x && hunterPosition.y == y) {
                selectedHunterPosition = hunterPosition;
                return true;
            }
        }
        return false;
    }

    /**
     * Moves the selected hunter to the target pos
     * Checks if move is valid and position is not occupied.
     * @param x target x coordinate
     * @param y target y coordinate
     * @return true if hunter moved successfully, false otherwise
     */
    public boolean moveHunter(int x, int y) {
        if (isGameOver || activePlayer != Player.HUNTER || selectedHunterPosition == null) {
            return false;
        }
        Position targetPosition = new Position(x, y);
        if (!movementValidator.isValidMove(selectedHunterPosition, targetPosition)) {
            return false;
        }
        if (movementValidator.isOccupied(targetPosition, fugitivePosition, hunterPositions)) {
            return false;
        }
        selectedHunterPosition.x = x;
        selectedHunterPosition.y = y;
        selectedHunterPosition = null;
        swithToNextPlayer();
        return true;
    }

    /**
     * here we update do our turns,
     * and switching to the next player.
     */
    private void swithToNextPlayer() {
        currentTurnNumber++;
        updateGameOverStatus();
        if (!isGameOver) {
            swapActivePlayers();
        }
    }

    /**
     * Switches the active player from fugitive to hunter and other way around
     */
    private void swapActivePlayers() {
        activePlayer = (activePlayer == Player.FUGITIVE)
                ? Player.HUNTER
                : Player.FUGITIVE;
    }

    /**
     * Checks if the game should end.
     * Game ends if fugitive is surrounded or max turns ahd been reached and no more are left
     */
    private void updateGameOverStatus() {
        boolean fugitiveCannotMove =
                !movementValidator.canFugitiveMove(fugitivePosition, hunterPositions);
        isGameOver = fugitiveCannotMove || currentTurnNumber >= maximumTurnCount;
    }

    /**
     * This is the winner message after game ends!
     * @return message indicating who won, or null if game not over
     */
    public String getWinnerMessage() {
        if (!isGameOver) return null;
        boolean fugitiveStillHasMoves =
                movementValidator.canFugitiveMove(fugitivePosition, hunterPositions);
        return fugitiveStillHasMoves
                ? "Fugitive won, they managed to escape!"
                : "Hunter won, the fugitive has been surrounded.";
    }

    public int maxTurnCount() { return maximumTurnCount; }
    public boolean isGameOver() { return isGameOver; }
    public Position getPosOfFugitive() { return fugitivePosition; }
    public int getCurrentTurnNumber() { return currentTurnNumber; }
    public Position getSelectedHunterPosition() { return selectedHunterPosition; }
    public int getBoardDimension() { return boardDimension; }
    public List<Position> getHunterPositions() { return hunterPositions; }
    public Player getActivePlayer() { return activePlayer; }
}