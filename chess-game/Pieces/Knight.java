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
        possibleMoves[0] = "Stay in place";
        possibleMoves[1] = "Move two squares forward, one square left";
        possibleMoves[2] = "Move two squares forward, one square right";
        possibleMoves[3] = "Move two squares backward, one square left";
        possibleMoves[4] = "Move two squares backward, one square right";
        possibleMoves[5] = "Move two squares left, one square forward";
        possibleMoves[6] = "Move two squares left, one square backward";
        possibleMoves[7] = "Move two squares right, one square forward";
        possibleMoves[8] = "Move two squares right, one square backward";
        possibleMoves[9] = "Move one squares forward, two square left";
        possibleMoves[10] = "Move one squares forward, two square right";
        possibleMoves[11] = "Move one squares backward, two square left";
        possibleMoves[12] = "Move one squares backward, two square right";
        possibleMoves[13] = "Move one squares left, two square forward";
        possibleMoves[14] = "Move one squares left, two square backward";
        possibleMoves[15] = "Move one squares right, two square forward";
        possibleMoves[16] = "Move one squares right, two square backward";
        return possibleMoves;
    }

}
