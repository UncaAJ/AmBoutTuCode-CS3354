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
        List<String> moves = new ArrayList<>();
        // Add logic for rook movement here
        // move as many spaces as possible forward, backward, left or right
        // cannot move past a piece
        // captures if opposite color piece is in path of movement
        moves[0] = "Stay in place";
        moves[1] = "Move one square forward";
        moves[2] = "Move two squares forward";
        moves[3] = "Move three squares forward";
        moves[4] = "Move four squares forward";
        moves[5] = "Move five squares forward";
        moves[6] = "Move six squares forward";
        moves[7] = "Move seven squares forward";
        moves[8] = "Move one square backward";
        moves[9] = "Move two squares backward";
        moves[10] = "Move three squares backward";
        moves[11] = "Move four squares backward";
        moves[12] = "Move five squares backward";
        moves[13] = "Move six squares backward";
        moves[14] = "Move seven squares backward";
        moves[15] = "Move one square left";
        moves[16] = "Move two squares left";
        moves[17] = "Move three squares left";
        moves[18] = "Move four squares left";
        moves[19] = "Move five squares left";
        moves[20] = "Move six squares left";
        moves[21] = "Move seven squares left";
        moves[22] = "Move one square right";
        moves[23] = "Move two squares right";
        moves[24] = "Move three squares right";
        moves[25] = "Move four squares right";
        moves[26] = "Move five squares right";
        moves[27] = "Move six squares right";
        moves[28] = "Move seven squares right";
        return moves;
    }


}
