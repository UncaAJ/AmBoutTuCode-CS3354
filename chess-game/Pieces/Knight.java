package Pieces;

import java.util.ArrayList;
import java.util.List;
/**
 * Represents a Knight chess piece.
 * A knight moves in an "L" shape: two squares in one direction and then one square perpendicular.
 */

public class Knight extends Piece {
    /**
     * Constructs a Knight with the specified color and position.
     *
     * @param color the color of the knight
     * @param position the initial position of the knight
     */
    public Knight(String color, String position) {
        super(color, position);
    }

    @Override
    public String getSymbol() {
        return this.color.equals("white") ? "wn" : "bn";
        // Using "n" for knight
    }

    @Override
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        // Calculate the potential moves based on the knight's unique movement pattern

        // Current position converted to coordinates (for simplicity in calculations)
        int[] currentPos = positionToCoordinates(this.position);

        // Possible moves as (dx, dy) pairs
        int[][] moves = {
                {2, 1}, {2, -1}, {-2, 1}, {-2, -1}, // Two squares up/down and one left/right
                {1, 2}, {1, -2}, {-1, 2}, {-1, -2}  // One square up/down and two left/right
        };

        for (int[] move : moves) {
            int newX = currentPos[0] + move[0];
            int newY = currentPos[1] + move[1];

            // Check if the new position is within board limits
            if (isValidPosition(newX, newY)) {
                possibleMoves.add(coordinatesToPosition(newX, newY));
            }
        }

        return possibleMoves;
    }

    /**
     * Converts position (e.g., "E4") to board coordinates (e.g., {4, 3}).
     *
     * @param position The position as a string
     * @return An array containing the coordinates
     */
    private int[] positionToCoordinates(String position) {
        int x = position.charAt(0) - 'A'; // Convert column letter to index (A=0, B=1, ...)
        int y = Character.getNumericValue(position.charAt(1)) - 1; // Convert row number to index (1=0, 2=1, ...)
        return new int[]{x, y};
    }

    /**
     * Converts board coordinates (e.g., {4, 3}) to position (e.g., "E4").
     *
     * @param x The x-coordinate (column)
     * @param y The y-coordinate (row)
     * @return The position as a string
     */
    private String coordinatesToPosition(int x, int y) {
        char column = (char) (x + 'A'); // Convert index back to letter
        int row = y + 1; // Convert index back to number
        return "" + column + row; // Return the position as a string
    }

    /**
     * Validates if the new position is within the board limits.
     *
     * @param x The x-coordinate
     * @param y The y-coordinate
     * @return true if valid, false otherwise
     */
    private boolean isValidPosition(int x, int y) {
        return x >= 0 && x < 8 && y >= 0 && y < 8; // Ensure within board limits
    }
}
