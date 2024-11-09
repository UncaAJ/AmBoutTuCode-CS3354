package Pieces;

import java.util.ArrayList;
import java.util.List;

import Board.Board;
import Utils.Position.Position;

/**
 * The {@code King} class represents a king chess piece. It extends the {@code Piece} class
 * and implements the specific behavior for calculating the possible moves of the king on the chessboard.
 * The king can move one square in any direction: horizontally, vertically, or diagonally.
 *
 * @author Ricky, Maya, Segundo
 */
public class King extends Piece{

    /**
     * Constructs a new {@code King} with a specified color and initial position on the chessboard.
     * The king's {@code hasMoved} flag is initialized to {@code false}.
     *
     * @param color The color of the king, either "white" or "black".
     * @param rowNum The row number where the king is placed (0-indexed).
     * @param colNum The column number where the king is placed (0-indexed).
     */
    public King(String color, int rowNum, int colNum){
        this.color = color;
        this.hasMoved = false;
        this.position = new Position(rowNum, colNum);
    }

    /**
     * Calculates the possible moves for this king on the given game board. The king can move one square
     * in any direction: horizontally, vertically, or diagonally. The method checks each direction to determine
     * if the move is valid. The king can move to an empty square or an enemy-occupied square, but it cannot
     * move to a square occupied by a friendly piece.
     *
     * @param gameBoard The current state of the chessboard, used to determine valid moves.
     * @return A list of {@code Position} objects representing the valid moves the king can make.
     */
    public List<Position> possibleMoves(Board gameBoard){
        List<Position> returnArray = new ArrayList<>();
        Position currentPos = this.position;
        Position tempPos;

        int [][] moves = {
                {1,0},{-1,0},{0,1},{0,-1},
                {1,1},{1,-1},{-1,1},{-1,-1}
        };
        for(int [] move : moves){
            tempPos = new Position(currentPos.getRowNum() + move[0], currentPos.getColNum() + (move[1]));
            if(tempPos.validPosition()){
                if(gameBoard.getPieceInPosition(tempPos) == null){// if position is empty
                    returnArray.add(tempPos); //add to list
                }else if(!gameBoard.getPieceInPosition(tempPos).getColor().equals(this.color)){
                    returnArray.add(tempPos); //enemy piece & move is possible
                }
            }
        }
        return returnArray;

    }

    /**
     * Returns a string representation of the king.
     * The string is formatted as the first letter of the color (e.g., "w" for white) followed by "K"
     * (for King). For example, "wK" represents a white king and "bK" represents a black king.
     *
     * @return A string representing the king, including its color.
     */
    public String toString(){
        return color.charAt(0) + "K";  // if white... returns wK
    }
}
