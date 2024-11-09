package Pieces;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import Board.Board;
import Utils.Position.Position;

/**
 * The {@code Bishop} class represents a bishop chess piece. It extends the {@code Piece} class
 * and implements the specific behavior for calculating the possible moves of a bishop on the chessboard.
 * A bishop can move diagonally any number of squares, provided it is not blocked by other pieces.
 *
 * @author Ricky, Maya, Segundo
 */
public class Bishop extends Piece{

    /**
     * Constructs a new {@code Bishop} with a specified color and initial position on the chessboard.
     *
     * @param color The color of the bishop, either "white" or "black".
     * @param rowNum The row number where the bishop is placed (0-indexed).
     * @param colNum The column number where the bishop is placed (0-indexed).
     */
    public Bishop(String color, int rowNum, int colNum){
        this.color = color;
        this.position = new Position(rowNum, colNum);
    }

    /**
     * Calculates the possible moves for this bishop on the given game board. The bishop moves diagonally
     * in all four diagonal directions (top-left, top-right, bottom-left, bottom-right). The method checks
     * each direction to add valid move positions to the list, considering any obstacles (friendly or enemy pieces).
     * The bishop can move to any square that is unoccupied or occupied by an enemy piece.
     *
     * @param gameBoard The current state of the chessboard, used to determine valid moves.
     * @return A list of {@code Position} objects representing the valid moves the bishop can make.
     */
    public List<Position> possibleMoves(Board gameBoard){
        List<Position> returnArray = new ArrayList<>();
        Position currentPos = this.position;
        Position tempPos;
        boolean reachedBorder = false;
        boolean reachedFriendly = false;
        boolean reachedEnemy = false;
        int numSpaces = 1;

        while(!reachedBorder && !reachedFriendly && !reachedEnemy){
            tempPos = currentPos.getPositionAboveCurrent(numSpaces).getPositionLeftOfCurrent(numSpaces);
            if (tempPos.validPosition()){
                if (gameBoard.getPieceInPosition(tempPos) == null){
                    returnArray.add(tempPos);
                }
                else if (Objects.equals(gameBoard.getPieceInPosition(tempPos).getColor(), this.color)){
                    reachedFriendly = true;
                }
                else{
                    reachedEnemy = true;
                    returnArray.add(tempPos);
                }
            }
            else{
                reachedBorder = true;
            }
            numSpaces++;
        }

        reachedBorder = false; reachedFriendly = false; reachedEnemy = false; numSpaces = 1;

        while(!reachedBorder && !reachedFriendly && !reachedEnemy){
            tempPos = currentPos.getPositionAboveCurrent(numSpaces).getPositionRightOfCurrent(numSpaces);
            if (tempPos.validPosition()){
                if (gameBoard.getPieceInPosition(tempPos) == null){
                    returnArray.add(tempPos);
                }
                else if (Objects.equals(gameBoard.getPieceInPosition(tempPos).getColor(), this.color)){
                    reachedFriendly = true;
                }
                else{
                    reachedEnemy = true;
                    returnArray.add(tempPos);
                }
            }
            else{
                reachedBorder = true;
            }
            numSpaces++;
        }

        reachedBorder = false; reachedFriendly = false; reachedEnemy = false; numSpaces = 1;

        while(!reachedBorder && !reachedFriendly && !reachedEnemy){
            tempPos = currentPos.getPositionBelowCurrent(numSpaces).getPositionLeftOfCurrent(numSpaces);
            if (tempPos.validPosition()){
                if (gameBoard.getPieceInPosition(tempPos) == null){
                    returnArray.add(tempPos);
                }
                else if (Objects.equals(gameBoard.getPieceInPosition(tempPos).getColor(), this.color)){
                    reachedFriendly = true;
                }
                else{
                    reachedEnemy = true;
                    returnArray.add(tempPos);
                }
            }
            else{
                reachedBorder = true;
            }
            numSpaces++;
        }

        reachedBorder = false; reachedFriendly = false; reachedEnemy = false; numSpaces = 1;

        while(!reachedBorder && !reachedFriendly && !reachedEnemy){
            tempPos = currentPos.getPositionBelowCurrent(numSpaces).getPositionRightOfCurrent(numSpaces);
            if (tempPos.validPosition()){
                if (gameBoard.getPieceInPosition(tempPos) == null){
                    returnArray.add(tempPos);
                }
                else if (Objects.equals(gameBoard.getPieceInPosition(tempPos).getColor(), this.color)){
                    reachedFriendly = true;
                }
                else{
                    reachedEnemy = true;
                    returnArray.add(tempPos);
                }
            }
            else{
                reachedBorder = true;
            }
            numSpaces++;
        }


        return returnArray;
    }

    /**
     * Returns a string representation of the bishop.
     * The string is formatted as the first letter of the color (e.g., "w" for white) followed by "B"
     * (for Bishop). For example, "wB" represents a white bishop and "bB" represents a black bishop.
     *
     * @return A string representing the bishop, including its color.
     */
    public String toString(){
        return color.charAt(0) + "B";  // if white... returns wB
    }
}