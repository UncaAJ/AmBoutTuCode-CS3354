package Pieces;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a King chess piece.
 * A king can move one square in any direction.
 */
public class King extends Piece {
    /**
     * Constructs a King with the specified color and position.
     *
     * @param color the color of the king
     * @param position the initial position of the king
     */
    public King(String color, String position) {
        super(color, position);
    }

    @Override
    public String getSymbol() {
        return this.color.equals("white") ? "wk" : "bk";
        // 'k' for king
    }

    @Override
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        int currentRow = getRow();
        int currentCol = getCol();

        // Define all possible directions the king can move
        int[][] directions = {
                {-1, 0}, // Move up
                {1, 0},  // Move down
                {0, -1}, // Move left
                {0, 1},  // Move right
                {-1, -1}, // Move up-left
                {-1, 1},  // Move up-right
                {1, -1},  // Move down-left
                {1, 1}    // Move down-right
        };

        // Iterate through each direction and check if the move is valid
        for (int[] direction : directions) {
            int newRow = currentRow + direction[0];
            int newCol = currentCol + direction[1];

            if (newRow >= 0 && newRow < 8 && newCol >= 0 && newCol < 8) {
                possibleMoves.add(convertToPosition(newCol, newRow));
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
