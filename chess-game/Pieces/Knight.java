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
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        // Add logic for knight movement here
        return possibleMoves;
    }

}
