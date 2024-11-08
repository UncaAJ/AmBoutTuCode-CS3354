import Utils.JavaSwingChessGame;

/**
 * Main class to start the Chess game.
 * Initializes and starts the chess game by creating an instance of JavaSwingChessGame.
 */
public class Main {

    /**
     * The entry point of the application.
     * Initializes the JavaSwingChessGame and starts the game.
     *
     * @param args Command line arguments (not used in this application).
     */
    public static void main(String[] args) {
        JavaSwingChessGame game = new JavaSwingChessGame();
        game.start();
    }
}
