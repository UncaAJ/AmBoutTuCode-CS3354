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
    public String getSymbol() {
        return this.color.equals("white") ? "wb" : "bb"; 
        // 'b' for bishop
    }

    @Override
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        // Add logic for bishop movement here
        // moves as many spaces as possible in diagonal directions (front left, front right, behind left, behind right)
        // captures if opposite color piece is in path of movement
        possibleMoves[0] = "Stay in place";
        possibleMoves[1] = "Move one square forward left";
        possibleMoves[2] = "Move two squares forward left";
        possibleMoves[3] = "Move three squares forward left";
        possibleMoves[4] = "Move four squares forward left";
        possibleMoves[5] = "Move five squares forward left";
        possibleMoves[6] = "Move six squares forward left";
        possibleMoves[7] = "Move seven squares forward left";
        possibleMoves[8] = "Move one square backward left";
        possibleMoves[9] = "Move two squares backward left";
        possibleMoves[10] = "Move three squares backward left";
        possibleMoves[11] = "Move four squares backward left";
        possibleMoves[12] = "Move five squares backward left";
        possibleMoves[13] = "Move six squares backward left";
        possibleMoves[14] = "Move seven squares backward left";
        possibleMoves[15] = "Move one square forward right";
        possibleMoves[16] = "Move two squares forward right";
        possibleMoves[17] = "Move three squares forward right";
        possibleMoves[18] = "Move four squares forward right";
        possibleMoves[19] = "Move five squares forward right";
        possibleMoves[20] = "Move six squares forward right";
        possibleMoves[21] = "Move seven squares forward right";
        possibleMoves[22] = "Move one square backward right";
        possibleMoves[23] = "Move two squares backward right";
        possibleMoves[24] = "Move three squares backward right";
        possibleMoves[25] = "Move four squares backward right";
        possibleMoves[26] = "Move five squares backward right";
        possibleMoves[27] = "Move six squares backward right";
        possibleMoves[28] = "Move seven squares backward right";
        return possibleMoves;
    }
}
