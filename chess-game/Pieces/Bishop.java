package Pieces;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Bishop chess piece.
 * A bishop can move any number of squares diagonally.
 */
public class Bishop extends Piece {
    /**
     * Constructs a Bishop with the specified color and position.
     *
     * @param color the color of the bishop
     * @param position the initial position of the bishop
     */
    public Bishop(String color, String position) {
        super(color, position);
    }

    @Override
    public String getSymbol() {
        return this.color.equals("white") ? "wb" : "bb";
        // 'b' for bishop
    }

    @Override
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        int currentRow = getRow();
        int currentCol = getCol();

        // Diagonal movements
        int[][] directions = {
                {-1, -1}, // Up-Left
                {-1, 1},  // Up-Right
                {1, -1},  // Down-Left
                {1, 1}    // Down-Right
        };

        for (int[] dir : directions) {
            int row = currentRow;
            int col = currentCol;

            while (true) {
                row += dir[0];
                col += dir[1];

                // Check bounds
                if (row < 0 || row >= 8 || col < 0 || col >= 8) {
                    break; // Exit if out of bounds
                }

                possibleMoves.add(convertToPosition(col, row)); // Add the position

                // Assuming the opponent's pieces are represented in a way that we can check
                // If there's an opponent's piece here, we can capture, but we stop moving
                // Uncomment and modify below if you have a method to check for pieces
                // if (isOpponentPiece(col, row)) {
                //     possibleMoves.add(convertToPosition(col, row)); // Add capture position
                //     break; // Stop moving in this direction after capturing
                // }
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
