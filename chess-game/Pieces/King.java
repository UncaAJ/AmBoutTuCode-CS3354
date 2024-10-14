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
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        // Add logic for king movement here
        return possibleMoves;
    }

}
