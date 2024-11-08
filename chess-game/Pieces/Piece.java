package Pieces;

import java.util.List;

import Utils.Position.Position;
import Board.Board;

/**
 * Abstract class representing a chess piece. Each piece has a color, a position on the board,
 * and a indicator as to whether it has moved.
 * Concrete subclasses of {@code Piece} represent specific types of chess pieces such as King, Queen, etc.
 *
 * @author Ricky, Maya, Segundo
 */
public abstract class Piece {

    /**
     * The color of the piece, either "white" or "black".
     */
    protected String color;

    /**
     * Flag indicating whether the piece has moved. Initialized to {@code false}.
     */
    protected boolean hasMoved = false;

    /**
     * The position of the piece on the board.
     */
    protected Position position;

    /**
     * Gets the color of the piece.
     *
     * @return A string representing the color of the piece (e.g., "white" or "black").
     */
    public String getColor() { return this.color; }

    /**
     * Gets the current position of the piece on the board.
     *
     * @return The position of the piece.
     */
    public Position getPosition() { return this.position; }

    /**
     * Sets whether the piece has moved.
     *
     * @param moved A boolean indicating whether the piece has moved. {@code true} if moved, {@code false} otherwise.
     */
    public void hasMoved(Boolean moved) { this.hasMoved = moved; }

    /**
     * Gets whether the piece has moved.
     *
     * @return {@code true} if the piece has moved, otherwise {@code false}.
     */
    public Boolean getHasMoved() { return this.hasMoved; }

    /**
     * Abstract method to calculate the possible moves for the piece.
     * Concrete subclasses must implement this method to return a list of valid positions
     * the piece can move to, based on the current game state.
     *
     * @param gameBoard The current state of the board, used to determine valid moves.
     * @return A list of positions representing the possible moves for the piece.
     */
    public abstract List<Position> possibleMoves(Board gameBoard);

}
