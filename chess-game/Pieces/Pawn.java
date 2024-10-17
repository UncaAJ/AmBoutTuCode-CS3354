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
        public String getSymbol() {
            return this.color.equals("white") ? "wp" : "bp";
            // 'p' for pawn
        }

    @Override
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        // Add logic for pawn movement here
        // if pawn is at starting position
        //  move two squares forward
        // else move one square forward
        // captures if opposite color piece is diagonally front left, front right
        possibleMoves[0] = "Stay in place";
        possibleMoves[1] = "Move forward two squares";
        possibleMoves[2] = "Move forward one squares";
        possibleMoves[3] = "Capture opponent at diagonal left";
        possibleMoves[4] = "Capture opponent at diagonal right";
        return possibleMoves;
    }

}

