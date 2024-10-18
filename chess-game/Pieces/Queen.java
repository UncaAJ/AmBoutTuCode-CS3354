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
