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
        possibleMoves.add("Stay in place");
        possibleMoves.add("Move one square forward left");
        possibleMoves.add("Move two squares forward left");
        possibleMoves.add("Move three squares forward left");
        possibleMoves.add("Move four squares forward left");
        possibleMoves.add("Move five squares forward left");
        possibleMoves.add("Move six squares forward left");
        possibleMoves.add("Move seven squares forward left");
        possibleMoves.add("Move one square backward left");
        possibleMoves.add("Move two squares backward left");
        possibleMoves.add("Move three squares backward left");
        possibleMoves.add("Move four squares backward left");
        possibleMoves.add("Move five squares backward left");
        possibleMoves.add("Move six squares backward left");
        possibleMoves.add("Move seven squares backward left");
        possibleMoves.add("Move one square forward right");
        possibleMoves.add("Move two squares forward right");
        possibleMoves.add("Move three squares forward right");
        possibleMoves.add("Move four squares forward right");
        possibleMoves.add("Move five squares forward right");
        possibleMoves.add("Move six squares forward right");
        possibleMoves.add("Move seven squares forward right");
        possibleMoves.add("Move one square backward right");
        possibleMoves.add("Move two squares backward right");
        possibleMoves.add("Move three squares backward right");
        possibleMoves.add("Move four squares backward right");
        possibleMoves.add("Move five squares backward right");
        possibleMoves.add("Move six squares backward right");
        possibleMoves.add("Move seven squares backward right");
        return possibleMoves;
    }
}
