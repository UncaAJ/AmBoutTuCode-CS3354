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
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        // Add logic for queen movement here
        return possibleMoves;
    }

}
