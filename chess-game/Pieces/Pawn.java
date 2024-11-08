package Pieces;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import Utils.Position.Position;
import Board.Board;

public class Pawn extends Piece {

    public Pawn(String color, int rowNum, int colNum){
        this.color = color;
        this.hasMoved = false;
        this.position = new Position(rowNum, colNum);
    }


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

    @Override
    public String toString(){
        return color.charAt(0) + "p";
    }
}
