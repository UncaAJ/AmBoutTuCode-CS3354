package Utils;

import java.util.Objects;

/**
 * Represents a position on a chessboard with row and column coordinates.
 * Provides methods for creating positions, adjusting them, and converting to and from chess notation.
 */
public class Position {
    private int x;
    private int y;

    /**
     * Constructs a Position object using row and column numbers.
     *
     * @param rowNum The row number (0-based).
     * @param colNum The column number (0-based).
     */
    public Position(int rowNum, int colNum){
        this.x = rowNum;
        this.y = colNum;
    }

    /**
     * Constructs a Position object from a chess notation string (e.g., "e2").
     *
     * @param stringPosition The chess position in notation format.
     */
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

    /**
     * Sets the position using row and column numbers.
     *
     * @param x The row number (0-based).
     * @param y The column number (0-based).
     */
    public void setPosition(int x, int y){
        this.x = x;
        this.y = y;
    }

    /**
     * Checks if the position is valid on an 8x8 chessboard.
     *
     * @return True if the position is within the board limits; false otherwise.
     */
    public boolean validPosition(){
        return (this.x >= 0 && this.x < 8 && this.y >= 0 && this.y < 8);
    }

    /**
     * Gets the position below the current position by a specified number of spaces.
     *
     * @param numSpaces The number of spaces to move downward.
     * @return A new Position object below the current position.
     */
    public Position getPositionBelowCurrent(int numSpaces){
        return new Position(x + numSpaces, y);
    }

    /**
     * Gets the position above the current position by a specified number of spaces.
     *
     * @param numSpaces The number of spaces to move upward.
     * @return A new Position object above the current position.
     */
    public Position getPositionAboveCurrent(int numSpaces){
        return new Position(x - numSpaces, y);
    }

    /**
     * Gets the position to the left of the current position by a specified number of spaces.
     *
     * @param numSpaces The number of spaces to move left.
     * @return A new Position object to the left of the current position.
     */
    public Position getPositionLeftOfCurrent(int numSpaces){
        return new Position(x, y - numSpaces);
    }

    /**
     * Gets the position to the right of the current position by a specified number of spaces.
     *
     * @param numSpaces The number of spaces to move right.
     * @return A new Position object to the right of the current position.
     */
    public Position getPositionRightOfCurrent(int numSpaces){
        return new Position(x, y + numSpaces);
    }

    /**
     * Gets the row number (0-based).
     *
     * @return The row number.
     */
    public int getRowNum(){
        return this.x;
    }

    /**
     * Gets the column number (0-based).
     *
     * @return The column number.
     */
    public int getColNum(){
        return this.y;
    }

    /**
     * Checks if this position is equal to another object.
     *
     * @param obj The object to compare with.
     * @return True if the positions are equal; false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Position position = (Position) obj;
        return x == position.x && y == position.y;
    }

    /**
     * Generates a hash code for this position to maintain consistency with equals.
     *
     * @return The hash code for this position.
     */
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    /**
     * Converts the position to chess notation (e.g., "e2").
     *
     * @return The position in chess notation.
     */
    @Override
    public String toString(){
        String[] columns = {"a", "b", "c", "d", "e", "f", "g", "h"};
        return columns[this.y] + (this.x + 1);
    }
}
