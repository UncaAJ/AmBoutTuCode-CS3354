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
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        // Add logic for pawn movement here
        return possibleMoves;
    }

}

