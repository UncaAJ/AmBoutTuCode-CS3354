package Pieces;

import java.util.ArrayList;
import java.util.List;
/**
 * Represents a Queen chess piece.
 * A queen can move any number of squares along a row, column, or diagonally.
 */

public class Queen extends Piece {
    /**
     * Constructs a Queen with the specified color and position.
     *
     * @param color the color of the queen
     * @param position the initial position of the queen
     */
    public Queen(String color, String position) {
        super(color, position);
    }

    @Override
    public String getSymbol() {
        return this.color.equals("white") ? "wq" : "bq"; 
        // 'q' for queen
    }

    @Override
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        int currentRow = getRow();
        int currentCol = getCol();

        // Directions: right, left, up, down, and the four diagonals
        int[][] directions = {
            {1, 0},   // Right
            {-1, 0},  // Left
            {0, 1},   // Up
            {0, -1},  // Down
            {1, 1},   // Up-right
            {1, -1},  // Up-left
            {-1, 1},  // Down-right
            {-1, -1}  // Down-left
        };

        // Check all directions
        for (int[] direction : directions) {
            int dRow = direction[0];
            int dCol = direction[1];
            for (int step = 1; step < 8; step++) { // Move up to 7 squares
                int newRow = currentRow + dRow * step;
                int newCol = currentCol + dCol * step;

                // Check if the new position is within bounds
                if (newRow < 0 || newRow >= 8 || newCol < 0 || newCol >= 8) {
                    break; // Out of bounds
                }

                Piece targetPiece = board.getPieceAt(newRow, newCol);
                if (targetPiece == null) {
                    // Empty square, add to possible moves
                    char file = (char) ('A' + newCol); // Convert column index to letter (A-H)
                    int rank = 8 - newRow; // Convert row index to rank (1-8)
                    possibleMoves.add("" + file + rank); // Add position in chess notation
                } else {
                    // If there is a piece, check for capture opportunity
                    if (!targetPiece.getColor().equals(this.color)) {
                        char file = (char) ('A' + newCol); // Convert column index to letter (A-H)
                        int rank = 8 - newRow; // Convert row index to rank (1-8)
                        possibleMoves.add("" + file + rank); // Capture position
                    }
                    break; // Can't move past pieces
                }
            }
        }

        return possibleMoves;
    }

}
