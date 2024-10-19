package Pieces;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Pawn chess piece.
 * A pawn can move forward one square, or two squares from its starting position.
 */
public class Pawn extends Piece {

    /**
     * Constructs a Pawn with the specified color and position.
     *
     * @param color the color of the pawn
     * @param position the initial position of the pawn
     */
    public Pawn(String color, String position) {
        super(color, position);
    }

    @Override
    public String getSymbol() {
        return this.color.equals("white") ? "wp" : "bp";
        // 'p' for pawn
    }

    @Override
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        int currentRow = getRow();
        int currentCol = getCol();
        int direction = color.equals("white") ? -1 : 1; // Move up for white, down for black

        // Move forward one square
        if (currentRow + direction >= 0 && currentRow + direction < 8) {
            possibleMoves.add(convertToPosition(currentCol, currentRow + direction));
        }

        // Move forward two squares from starting position
        if ((color.equals("white") && currentRow == 6) || (color.equals("black") && currentRow == 1)) {
            possibleMoves.add(convertToPosition(currentCol, currentRow + 2 * direction));
        }

        // Capturing moves
        if (currentRow + direction >= 0 && currentRow + direction < 8) {
            if (currentCol - 1 >= 0) {
                possibleMoves.add(convertToPosition(currentCol - 1, currentRow + direction)); // Capture left
            }
            if (currentCol + 1 < 8) {
                possibleMoves.add(convertToPosition(currentCol + 1, currentRow + direction)); // Capture right
            }
        }

        return possibleMoves;
    }

    // Helper method to convert column and row indices to chess notation
    private String convertToPosition(int col, int row) {
        char file = (char) ('A' + col); // Convert column index to letter (A-H)
        int rank = 8 - row; // Convert row index to rank (1-8)
        return "" + file + rank; // Return the position in chess notation (e.g., "E4")
    }
}
