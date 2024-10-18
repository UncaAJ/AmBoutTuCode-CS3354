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
        // Add logic for knight movement here
        // move two squares forward or backward and one square to the left or right
        // move two squares to the left or right and one square forward or backward
        // move one square forward or backward and two squares to the left or right
        // move one square to the left or right and one square forward or backward
        // captures if opposite color piece is at the final square of knight's movement
        possibleMoves.add("Stay in place");
        possibleMoves.add("Move two squares forward, one square left");
        possibleMoves.add("Move two squares forward, one square right");
        possibleMoves.add("Move two squares backward, one square left");
        possibleMoves.add("Move two squares backward, one square right");
        possibleMoves.add("Move two squares left, one square forward");
        possibleMoves.add("Move two squares left, one square backward");
        possibleMoves.add("Move two squares right, one square forward");
        possibleMoves.add("Move two squares right, one square backward");
        possibleMoves.add("Move one squares forward, two square left");
        possibleMoves.add("Move one squares forward, two square right");
        possibleMoves.add("Move one squares backward, two square left");
        possibleMoves.add("Move one squares backward, two square right");
        possibleMoves.add("Move one squares left, two square forward");
        possibleMoves.add("Move one squares left, two square backward");
        possibleMoves.add("Move one squares right, two square forward");
        possibleMoves.add("Move one squares right, two square backward");
        return possibleMoves;
    }

}
