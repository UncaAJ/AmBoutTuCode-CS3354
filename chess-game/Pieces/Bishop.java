package Pieces;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import Board.Board;
import Utils.Position.Position;

public class Bishop extends Piece{

    public Bishop(String color, int rowNum, int colNum){
        this.color = color;
        this.position = new Position(rowNum, colNum);
    }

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

    public String toString(){
        return color.charAt(0) + "B";  // if white... returns wB
    }
}