public class ControllerHelp {

    /**
     * Sees if it's currently the fugitives turn to play.
     * @param gameModel the game model to check
     * @return true if fugitive's turn, false if  it hunters turn
     */
    public static boolean isItTheFugitivesTurn(GameModel gameModel) {
        return gameModel.getActivePlayer() == Player.FUGITIVE;
    }

    /**
     * Here we try to move the fugitive to the target position.
     * @param gameModel the game model
     * @param targetXCoordinate x position to move to
     * @param targetYCoordinate y position to move to
     * @return true if move was successful, false otherwise
     */
    public static boolean letFugitiveMove(
            GameModel gameModel,
            int targetXCoordinate,
            int targetYCoordinate
    ) {
        return gameModel.moveTheFugitive(targetXCoordinate, targetYCoordinate);
    }

    /**
     * Deals with the hunter's action , either selects a hunter or moves the selected hunter.
     * First click selects a hunter, second click moves it.
     * @param gameModel the game model
     * @param x x position clicked
     * @param y y position clicked
     * @return true if hunter moved successfully, false if just selected
     */
    public static boolean letHunterMove(GameModel gameModel, int x, int y) {
        if (gameModel.getSelectedHunterPosition() == null) {
            gameModel.selectHunter(x, y);
            return false;
        }
        return gameModel.moveHunter(x, y);
    }
}