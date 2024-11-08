package Pieces;

import java.util.List;

import Utils.Position.Position;
import Board.Board;

public abstract class Piece {

    protected String color;
    protected boolean hasMoved = false;
    protected Position position;

    public String getColor() { return this.color; }

    public Position getPosition() { return this.position; }

    public void hasMoved(Boolean moved) { this.hasMoved = moved; }

    public Boolean getHasMoved() { return this.hasMoved; }

    public abstract List<Position> possibleMoves(Board gameBoard);

}
