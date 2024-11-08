package Pieces;

import java.util.List;
import Board.Board;
import Utils.Position.Position;

/**
 * The {@code Queen} class represents a queen chess piece. It extends the {@code Piece} class
 * and implements specific behavior for calculating the queen's possible moves on the chessboard.
 * The queen can move horizontally, vertically, and diagonally any number of squares.
 *
 * @author Ricky, Maya, Segundo
 */
public class Queen extends Piece{

    /**
     * Constructs a new {@code Queen} with a specified color and initial position on the chessboard.
     *
     * @param color The color of the queen, either "white" or "black".
     * @param rowNum The row number where the queen is placed (0-indexed).
     * @param colNum The column number where the queen is placed (0-indexed).
     */
    public Queen(String color, int rowNum, int colNum){
        this.color = color;
        this.position = new Position(rowNum, colNum);
    }

    /**
     * Calculates the possible moves for this queen on the given game board. The queen can move like
     * both a rook and a bishop, so this method combines the possible moves of a rook and a bishop
     * and returns the union of these two sets of moves.
     *
     * @param gameBoard The current state of the chessboard, used to determine valid moves.
     * @return A list of {@code Position} objects representing the valid moves the queen can make.
     */
    public List<Position> possibleMoves(Board gameBoard){
        List<Position> returnArray;
        List<Position> tempArray;

        returnArray = new Rook(this.color, position.getRowNum(), position.getColNum()).possibleMoves(gameBoard);
        tempArray = new Bishop(this.color, position.getRowNum(), position.getColNum()).possibleMoves(gameBoard);

        for (Position pos : tempArray){
            if (!returnArray.contains(pos)){
                returnArray.add(pos);
            }
        }

        return returnArray;
    }

    /**
     * Returns a string representation of the queen.
     * The string is formatted as the first letter of the color (e.g., "w" for white) followed by "Q"
     * (for Queen). For example, "wQ" represents a white queen and "bQ" represents a black queen.
     *
     * @return A string representing the queen, including its color.
     */
    public String toString(){
        return color.charAt(0) + "Q";  // if white... returns wQ
    }
}
