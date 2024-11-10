package Utils;

import java.util.Objects;

public class Position {
    private int x;
    private int y;

    // Constructor for row and column numbers
    public Position(int rowNum, int colNum){
        this.x = rowNum;
        this.y = colNum;
    }

    // Constructor for chess notation (e.g., "e2")
    public Position(String stringPosition){
        int rowNum;
        int colNum;

        // Convert the string position to row and column indices
        rowNum = switch (stringPosition.charAt(1)) {
            case '2' -> 1;
            case '3' -> 2;
            case '4' -> 3;
            case '5' -> 4;
            case '6' -> 5;
            case '7' -> 6;
            case '8' -> 7;
            default -> 0;
        };

        colNum = switch (stringPosition.charAt(0)) {
            case 'b' -> 1;
            case 'c' -> 2;
            case 'd' -> 3;
            case 'e' -> 4;
            case 'f' -> 5;
            case 'g' -> 6;
            case 'h' -> 7;
            default -> 0;
        };

        this.x = rowNum;
        this.y = colNum;
    }

    // Set the position using row and column numbers
    public void setPosition(int x, int y){
        this.x = x;
        this.y = y;
    }

    // Check if the position is valid (within board limits)
    public boolean validPosition(){
        return (this.x >= 0 && this.x < 8 && this.y >= 0 && this.y < 8);
    }

    // Get position below the current position by numSpaces
    public Position getPositionBelowCurrent(int numSpaces){
        return new Position(x + numSpaces, y);
    }

    // Get position above the current position by numSpaces
    public Position getPositionAboveCurrent(int numSpaces){
        return new Position(x - numSpaces, y);
    }

    // Get position to the left of the current position by numSpaces
    public Position getPositionLeftOfCurrent(int numSpaces){
        return new Position(x, y - numSpaces);
    }

    // Get position to the right of the current position by numSpaces
    public Position getPositionRightOfCurrent(int numSpaces){
        return new Position(x, y + numSpaces);
    }

    // Get row number (0-based)
    public int getRowNum(){
        return this.x;
    }

    // Get column number (0-based)
    public int getColNum(){
        return this.y;
    }

    // Override equals method to compare positions
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Position position = (Position) obj;
        return x == position.x && y == position.y;
    }

    // Override hashCode method to maintain consistency with equals
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    // Convert position to chess notation (e.g., "e2")
    public String toString(){
        String[] columns = {"a", "b", "c", "d", "e", "f", "g", "h"};
        return columns[this.y] + (this.x + 1);
    }
}
