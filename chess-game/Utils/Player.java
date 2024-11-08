package Utils;

import java.util.ArrayList;
import java.util.Objects;
import java.util.List;

import Board.Board;
import Pieces.*;

/**
 * The Player class represents a player in the chess game.
 * Each player has a color and a list of available pieces on the chessboard.
 */
public class Player {

    private final String color; // The color of the player's pieces (e.g., "White" or "Black")
    private final List<Piece> availablePieces; // List of the player's available pieces

    /**
     * Constructor to create a new Player with a given color and associated game board.
     * This constructor also updates the list of available pieces based on the current game board.
     *
     * @param color The color of the player's pieces (e.g., "White" or "Black").
     * @param gameBoard The current game board used to initialize the available pieces.
     */
    public Player(String color, Board gameBoard){
        this.color = color;
        this.availablePieces = new ArrayList<>();
        this.updateAvailablePieces(gameBoard);
    }

    /**
     * Retrieves the color of the player.
     *
     * @return The color of the player's pieces (e.g., "White" or "Black").
     */
    public String getColor(){
        return this.color;
    }

    /**
     * Retrieves the list of available pieces for the player.
     * The list is updated to reflect the current state of the game board.
     *
     * @param gameBoard The current game board used to update the list of available pieces.
     * @return A list of the player's available pieces.
     */
    public List<Piece> getAvailablePieces(Board gameBoard){
        this.updateAvailablePieces(gameBoard);
        return this.availablePieces;
    }

    /**
     * Updates the list of available pieces for the player.
     * This method scans the game board and adds the pieces of the player's color
     * to the availablePieces list.
     *
     * @param gameBoard The current game board to scan for the player's pieces.
     */
    private void updateAvailablePieces(Board gameBoard){
        availablePieces.clear(); // Clear the existing list of available pieces
        // Loop through the board to find the player's pieces
        for (int rowNum = 0; rowNum < 8; rowNum++){
            for (int colNum = 0; colNum < 8; colNum++){
                Piece selectedPiece = gameBoard.getPieceInPosition(rowNum, colNum);
                // If the piece exists and matches the player's color, add it to available pieces
                if (selectedPiece != null && Objects.equals(this.color, selectedPiece.getColor())){
                    availablePieces.add(selectedPiece);
                }
            }
        }
    }
}
