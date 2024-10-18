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
    public String getSymbol() {
        return this.color.equals("white") ? "wr" : "br"; 
        // 'r' for rook
    }

    @Override
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        // Add logic for rook movement here
        // move as many spaces as possible forward, backward, left or right
        // cannot move past a piece
        // captures if opposite color piece is in path of movement
        possibleMoves.add("Stay in place");
        possibleMoves.add("Move one square forward");
        possibleMoves.add("Move two squares forward");
        possibleMoves.add("Move three squares forward");
        possibleMoves.add("Move four squares forward");
        possibleMoves.add("Move five squares forward");
        possibleMoves.add("Move six squares forward");
        possibleMoves.add("Move seven squares forward");
        possibleMoves.add("Move one square backward");
        possibleMoves.add("Move two squares backward");
        possibleMoves.add("Move three squares backward");
        possibleMoves.add("Move four squares backward");
        possibleMoves.add("Move five squares backward");
        possibleMoves.add("Move six squares backward");
        possibleMoves.add("Move seven squares backward");
        possibleMoves.add("Move one square left");
        possibleMoves.add("Move two squares left");
        possibleMoves.add("Move three squares left");
        possibleMoves.add("Move four squares left");
        possibleMoves.add("Move five squares left");
        possibleMoves.add("Move six squares left");
        possibleMoves.add("Move seven squares left");
        possibleMoves.add("Move one square right");
        possibleMoves.add("Move two squares right");
        possibleMoves.add("Move three squares right");
        possibleMoves.add("Move four squares right");
        possibleMoves.add("Move five squares right");
        possibleMoves.add("Move six squares right");
        possibleMoves.add("Move seven squares right");
        return possibleMoves;
    }


}
