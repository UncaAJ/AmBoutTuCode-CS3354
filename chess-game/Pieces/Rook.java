package Pieces;

import java.util.ArrayList;
import java.util.List;
/**
 * Represents a Rook chess piece.
 * A rook can move any number of squares along a row or column.
 */

public class Rook extends Piece {
    /**
     * Constructs a Rook with the specified color and position.
     *
     * @param color the color of the rook
     * @param position the initial position of the rook
     */
    public Rook(String color,String position) {
        super(color,position);
    }

    @Override
    public List<String> possibleMoves() {
        List<String> moves = new ArrayList<>();
        // Add logic for rook movement here
        return moves;
    }


}
