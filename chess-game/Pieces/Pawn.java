package Pieces;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import Utils.Position.Position;
import Board.Board;

/**
 * The {@code Pawn} class represents a pawn chess piece. It extends the {@code Piece} class
 * and implements the specific behavior for calculating the possible moves of the pawn on the chessboard.
 * A pawn has unique movement rules: it moves one square forward, can move two squares forward from its starting position,
 * and captures diagonally. Additionally, pawns can promote when they reach the opposite side of the board.
 *
 * @author Ricky, Maya, Segundo
 */
public class Pawn extends Piece {

    /**
     * Constructs a new {@code Pawn} with a specified color and initial position on the chessboard.
     * The pawn's {@code hasMoved} flag is initialized to {@code false}.
     *
     * @param color The color of the pawn, either "white" or "black".
     * @param rowNum The row number where the pawn is placed (0-indexed).
     * @param colNum The column number where the pawn is placed (0-indexed).
     */
    public Pawn(String color, int rowNum, int colNum){
        this.color = color;
        this.hasMoved = false;
        this.position = new Position(rowNum, colNum);
    }

    /**
     * Calculates the possible moves for this pawn on the given game board. The pawn moves differently
     * based on its color: white pawns move down the board, while black pawns move up. A pawn can move forward one
     * square if that square is empty. If the pawn has not yet moved, it can move forward two squares. Additionally,
     * the pawn can capture an enemy piece diagonally one square ahead.
     *
     * @param gameBoard The current state of the chessboard, used to determine valid moves.
     * @return A list of {@code Position} objects representing the valid moves the pawn can make.
     */
    public List<Position> possibleMoves(Board gameBoard){
        List<Position> returnArray = new ArrayList<>();
        Position currentPos = this.position;
        Position tempPos;

        if(Objects.equals(this.color, "white")){
            tempPos = currentPos.getPositionBelowCurrent(1); // 1 space ahead
            if (tempPos.validPosition()){
                if (gameBoard.getPieceInPosition(tempPos) == null){
                    returnArray.add(tempPos);
                }
            }
            if (!hasMoved){
                tempPos =  currentPos.getPositionBelowCurrent(2);
                if (tempPos.validPosition() && gameBoard.getPieceInPosition(currentPos.getPositionBelowCurrent(1)) == null){ // makes sure pawn can't jump over a piece
                    if (gameBoard.getPieceInPosition(tempPos) == null){
                        returnArray.add(tempPos);
                    }
                }
            }

            tempPos = currentPos.getPositionBelowCurrent(1).getPositionLeftOfCurrent(1);
            if (tempPos.validPosition()){
                if (gameBoard.getPieceInPosition(tempPos) != null){
                    if (!Objects.equals(gameBoard.getPieceInPosition(tempPos).getColor(), this.color)){
                        returnArray.add(tempPos);
                    }
                }

            }
            tempPos = currentPos.getPositionBelowCurrent(1).getPositionRightOfCurrent(1);
        }
        else{
            tempPos = currentPos.getPositionAboveCurrent(1);
            if (tempPos.validPosition()){
                if (gameBoard.getPieceInPosition(tempPos) == null){
                    returnArray.add(tempPos);
                }
            }
            if (!hasMoved){
                tempPos = currentPos.getPositionAboveCurrent(2);
                if (tempPos.validPosition() && gameBoard.getPieceInPosition(currentPos.getPositionAboveCurrent(1)) == null){
                    if (gameBoard.getPieceInPosition(tempPos) == null){
                        returnArray.add(tempPos);
                    }
                }
            }

            tempPos = currentPos.getPositionAboveCurrent(1).getPositionLeftOfCurrent(1);
            if (tempPos.validPosition()){
                if (gameBoard.getPieceInPosition(tempPos) != null){
                    if (!Objects.equals(gameBoard.getPieceInPosition(tempPos).getColor(), this.color)){
                        returnArray.add(tempPos);
                    }
                }
            }
            tempPos = currentPos.getPositionAboveCurrent(1).getPositionRightOfCurrent(1);
        }
        if (tempPos.validPosition()){
            if (gameBoard.getPieceInPosition(tempPos) != null){
                if (!Objects.equals(gameBoard.getPieceInPosition(tempPos).getColor(), this.color)){
                    returnArray.add(tempPos);
                }
            }
        }

        return returnArray;
    }
    
    /**
     * Returns a string representation of the pawn.
     * The string is formatted as the first letter of the color (e.g., "w" for white) followed by "p"
     * (for Pawn). For example, "wP" represents a white pawn and "bP" represents a black pawn.
     *
     * @return A string representing the pawn, including its color.
     */
    @Override
    public String toString(){
        return color.charAt(0) + "p";
    }
}
