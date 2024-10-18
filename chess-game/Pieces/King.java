package Pieces;

import java.util.ArrayList;
import java.util.List;
/**
 * Represents a King chess piece.
 * A king can move one square in any direction.
 */
public class King extends Piece {
    /**
     * Constructs a King with the specified color and position.
     *
     * @param color the color of the king
     * @param position the initial position of the king
     */
    public King(String color, String position) {
        super(color, position);
    }

    @Override
    public String getSymbol() {
        return this.color.equals("white") ? "wk" : "bk"; 
        // 'k' for king
    }

    @Override
    public List<String> possibleMoves() {
        List<String> possibleMoves = new ArrayList<>();
        // Add logic for king movement here
        // can move only one space per turn in any direction
        // captures if opposite color piece is in path of movement
        // if captured, game is over
        possibleMoves.add("Stay in place");
        possibleMoves.add("Move one place left");
        possibleMoves.add("Move one place forward left");
        possibleMoves.add("Move one place forward");
        possibleMoves.add("Move one place forward right");
        possibleMoves.add("Move one place right");
        possibleMoves.add("Move one place backward right");
        possibleMoves.add("Move one place backward");
        possibleMoves.add("Move one place backward left");
        return possibleMoves;
    }

}
