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
        super(color,position);
    }

    @Override
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        // Add logic for bishop movement here
        return possibleMoves;
    }
}
