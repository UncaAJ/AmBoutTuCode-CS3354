package Pieces;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import Board.Board;
import Utils.Position.Position;

/**
 * The {@code Rook} class represents a rook chess piece. It extends the {@code Piece} class
 * and implements the specific behavior for calculating the possible moves of the rook on the chessboard.
 * A rook moves horizontally or vertically across the board, any number of squares, until it hits the edge of the board
 * or is blocked by another piece.
 *
 * @author Ricky, Maya, Segundo
 */
public class Rook extends Piece{

    /**
     * Constructs a new {@code Rook} with a specified color and initial position on the chessboard.
     * The rook's {@code hasMoved} flag is initialized to {@code false}.
     *
     * @param color The color of the rook, either "white" or "black".
     * @param rowNum The row number where the rook is placed (0-indexed).
     * @param colNum The column number where the rook is placed (0-indexed).
     */
    public Rook(String color, int rowNum, int colNum){
        this.color = color;
        this.position = new Position(rowNum, colNum);
        this.hasMoved = false;
    }

    /**
     * Calculates the possible moves for this rook on the given game board. The rook moves horizontally or vertically
     * any number of squares. It can continue moving until it encounters another piece, at which point it may capture
     * an enemy piece or stop if a friendly piece is encountered. The rook is blocked by the edge of the board or
     * other pieces.
     *
     * @param gameBoard The current state of the chessboard, used to determine valid moves.
     * @return A list of {@code Position} objects representing the valid moves the rook can make.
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
            tempPos = currentPos.getPositionAboveCurrent(numSpaces);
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
            tempPos = currentPos.getPositionRightOfCurrent(numSpaces);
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
            tempPos = currentPos.getPositionBelowCurrent(numSpaces);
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
            tempPos = currentPos.getPositionLeftOfCurrent(numSpaces);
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
     * Returns a string representation of the rook.
     * The string is formatted as the first letter of the color (e.g., "w" for white) followed by "R"
     * (for Rook). For example, "wR" represents a white rook and "bR" represents a black rook.
     *
     * @return A string representing the rook, including its color.
     */
    public String toString(){
        return color.charAt(0) + "R";  // if white... returns wR
    }
}
