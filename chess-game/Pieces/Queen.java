package Pieces;

import java.util.List;
import Board.Board;
import Utils.Position.Position;

public class Queen extends Piece{

    public Queen(String color, int rowNum, int colNum){
        this.color = color;
        this.position = new Position(rowNum, colNum);
    }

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

    public String toString(){
        return color.charAt(0) + "Q";  // if white... returns wQ
    }
}
