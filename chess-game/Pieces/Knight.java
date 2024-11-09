package Pieces;

import java.util.ArrayList;
import java.util.List;

import Board.Board;
import Utils.Position.Position;

/**
 * The {@code Knight} class represents a knight chess piece. It extends the {@code Piece} class
 * and implements the specific behavior for calculating the possible moves of the knight on the chessboard.
 * The knight has a unique movement pattern: it moves in an "L" shape, which is two squares in one direction
 * and one square perpendicular to that direction, or vice versa.
 *
 * @author Ricky, Maya, Segundo
 */
public class Knight extends Piece {

    /**
     * Constructs a new {@code Knight} with a specified color and initial position on the chessboard.
     *
     * @param color The color of the knight, either "white" or "black".
     * @param rowNum The row number where the knight is placed (0-indexed).
     * @param colNum The column number where the knight is placed (0-indexed).
     */
    public Knight(String color, int rowNum, int colNum){
        this.color = color;
        this.position = new Position(rowNum, colNum);
    }

    /**
     * Calculates the possible moves for this knight on the given game board. The knight moves in an "L" shape,
     * which can be represented as two squares in one direction and one square perpendicular, or vice versa.
     * The method checks all eight possible "L" shaped moves, ensuring that the knight can move to an empty square
     * or a square occupied by an enemy piece, but not a square occupied by a friendly piece.
     *
     * @param gameBoard The current state of the chessboard, used to determine valid moves.
     * @return A list of {@code Position} objects representing the valid moves the knight can make.
     */
    public List<Position> possibleMoves(Board gameBoard){
        List<Position> returnArray = new ArrayList<>();
        Position currentPos = this.position;
        Position tempPos;

        int [][] moves = {
                {2,1},{2,-1},{-2,1},{-2,-1},{1,2},{1,-2},{-1,2},{-1,-2}
        };

        for(int [] move : moves){
            tempPos = new Position(currentPos.getRowNum() + move[0], currentPos.getColNum()+ move[1]);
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
     * Returns a string representation of the knight.
     * The string is formatted as the first letter of the color (e.g., "w" for white) followed by "N"
     * (for Knight). For example, "wN" represents a white knight and "bN" represents a black knight.
     *
     * @return A string representing the knight, including its color.
     */
    public String toString(){
        return color.charAt(0) + "N";  // if white... returns wN
    }
}
