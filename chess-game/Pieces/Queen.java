package Pieces;

import java.util.ArrayList;
import java.util.List;
/**
 * Represents a Queen chess piece.
 * A queen can move any number of squares along a row, column, or diagonally.
 */

public class Queen extends Piece {
    /**
     * Constructs a Queen with the specified color and position.
     *
     * @param color the color of the queen
     * @param position the initial position of the queen
     */
    public Queen(String color, String position) {
        super(color, position);
    }

    @Override
    public String getSymbol() {
        return this.color.equals("white") ? "wq" : "bq"; 
        // 'q' for queen
    }

    @Override
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        // Add logic for queen movement here
        // moves as many spaces as possible in any direction
        // catpures if opposite color piece is in path of movement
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
        possibleMoves[29] = "Move one square forward";
        possibleMoves[30] = "Move two squares forward";
        possibleMoves[31] = "Move three squares forward";
        possibleMoves[32] = "Move four squares forward";
        possibleMoves[33] = "Move five squares forward";
        possibleMoves[34] = "Move six squares forward";
        possibleMoves[35] = "Move seven squares forward";
        possibleMoves[36] = "Move one square backward";
        possibleMoves[37] = "Move two squares backward";
        possibleMoves[38] = "Move three squares backward";
        possibleMoves[39] = "Move four squares backward";
        possibleMoves[40] = "Move five squares backward";
        possibleMoves[41] = "Move six squares backward";
        possibleMoves[42] = "Move seven squares backward";
        possibleMoves[43] = "Move one square left";
        possibleMoves[44] = "Move two squares left";
        possibleMoves[45] = "Move three squares left";
        possibleMoves[46] = "Move four squares left";
        possibleMoves[47] = "Move five squares left";
        possibleMoves[48] = "Move six squares left";
        possibleMoves[49] = "Move seven squares left";
        possibleMoves[50] = "Move one square right";
        possibleMoves[51] = "Move two squares right";
        possibleMoves[52] = "Move three squares right";
        possibleMoves[53] = "Move four squares right";
        possibleMoves[54] = "Move five squares right";
        possibleMoves[55] = "Move six squares right";
        possibleMoves[56] = "Move seven squares right";
        return possibleMoves;
    }

}
