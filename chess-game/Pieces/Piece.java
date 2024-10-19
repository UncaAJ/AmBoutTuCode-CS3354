package Pieces;

import java.util.List;

/**
 * Represents an abstract chess piece.
 * Defines common attributes and methods for all chess pieces.
 */

public abstract class Piece {
    protected String color;
    protected String position;

    /**
     * Constructs a Piece with the specified color and position.
     *
     * @param color    the color of the piece
     * @param position the initial position of the piece
     */
    public Piece(String color, String position) {
        this.color = color;
        this.position = position;
    }

    /**
     * Gets the color of the piece.
     *
     * @return the color of the piece
     */
    public String getColor() {
        return color;
    }

    /**
     * Gets the position of the piece.
     *
     * @return the position of the piece
     */
    public String getPosition() {
        return position;
    }

    /**
     * Abstract method to get possible moves for the piece.
     *
     * @return a list of possible positions the piece can move to
     */
    public abstract List<String> possibleMoves();


    /**
     * Abstract method to retrieve the symbol representing the piece.
     *
     * @return a string symbol indicating the type and color of the piece
     */
    public abstract String getSymbol();

    public int getRow() {
        return 8 - Character.getNumericValue(position.charAt(1)); // Convert to row index
    }

    public int getCol() {
        return position.charAt(0) - 'A'; // Convert to column index
    }

    public void setPosition(String newPosition) {
        this.position = newPosition; // Update the position of the piece
    }
}
