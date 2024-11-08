package Board;

import java.util.List;
import java.util.Objects;
import Pieces.*;
import Utils.Player;
import Utils.Position.Position;

/**
 * The Board class initializes the pieces and the logic for the chess game.
 */
public class Board {

    /**
     * A 2D array representing the chessboard.
     */
    private final Piece[][] board = new Piece[8][8];

    /**
     * Constructs a Board object and initializes the chessboard with the default piece setup.
     * This constructor calls the Initialize method to place all pieces in their starting positions.
     */
    public Board(){
        this.Initialize();
    }

    /**
     * Initializes the chessboard with the default starting piece arrangement.
     * This method places all pieces in their respective starting positions on the board.
     */
    private void Initialize(){
        for (int x = 0; x<board.length; x++){
            for (int y = 0; y<board[0].length; y++){
                board[x][y] = null;
            }
        }

        for(int x=0; x<8; x++){
            board[1][x] = new Pawn("white", 1, x);
        }

        for(int x=0; x<8; x++){
            board[6][x] = new Pawn("black", 6, x);
        }

        //Rooks
        board[0][0] = new Rook("white", 0, 0);
        board[0][7] = new Rook("white", 0, 7);
        board[7][7] = new Rook("black", 7, 7);
        board[7][0] = new Rook("black", 7, 0);

        //Knights
        board[0][1] = new Knight("white", 0, 1);
        board[0][6] = new Knight("white", 0, 6);
        board[7][6] = new Knight("black", 7, 6);
        board[7][1] = new Knight("black", 7, 1);

        //Bishops
        board[0][2] = new Bishop("white", 0, 2);
        board[0][5] = new Bishop("white", 0, 5);
        board[7][2] = new Bishop("black", 7, 2);
        board[7][5] = new Bishop("black", 7, 5);

        //Queens
        board[0][3] = new Queen("white", 0, 3);
        board[7][3] = new Queen("black", 7, 3);

        //Kings
        board[0][4] = new King("white", 0, 4);
        board[7][4] = new King("black", 7, 4);
    }

    /**
     * Determines if a move is valid for a given piece based on its possible moves and whether the move would result in a check.
     * This method checks if the move is within the valid set of possible moves for the piece and verifies that
     * the move does not place the player's own king in check.
     *
     * @param oldPositionString The current position of the piece being moved, represented as a string (e.g., "A2").
     * @param newPositionString The target position to which the piece is moving, represented as a string (e.g., "A4").
     * @return true if the move is valid (i.e., the move is legal and does not cause a check); false otherwise.
     */
    public boolean isValidMove(String oldPositionString, String newPositionString){
        boolean inMoveSet = false;
        boolean causesCheck = false;
        Piece erasedContents;
        Piece movingPiece = getPieceInPosition(oldPositionString);
        List<Position> possibleMoves = movingPiece.possibleMoves(this);

        for (Position pos : possibleMoves){
            if (pos.toString().equals(newPositionString)){
                inMoveSet = true;
            }
        }

        if (inMoveSet){
            Boolean pieceHasMoved = movingPiece.getHasMoved();
            erasedContents = this.getPieceInPosition(newPositionString);

            this.movePiece(oldPositionString, newPositionString);
            if (this.inCheck(movingPiece.getColor())){
                causesCheck = true;
            }

            this.movePiece(newPositionString, oldPositionString);
            Position tempPos = new Position(newPositionString);
            board[tempPos.getRowNum()][tempPos.getColNum()] = erasedContents;

            if(!pieceHasMoved){
                movingPiece.hasMoved(false);
            }
        }

        return inMoveSet && !causesCheck;
    }

    /**
     * Checks if the king of the specified player is in check. A king is in check if an opponent's piece can move
     * to the square where the king is currently positioned, effectively threatening it.
     *
     * @param colorOfPlayer The color of the player whose king is being checked (either "white" or "black").
     * @return true if the player's king is in check; false otherwise.
     */
    private Boolean inCheck(String colorOfPlayer){
        Position kingPosition = kingPosition(colorOfPlayer);
        String enemyColor = (colorOfPlayer.equals("white")) ? "black" : "white";
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 8; j++){
                if (board[i][j] != null && board[i][j].getColor().equals(enemyColor)){
                    List<Position> possibleMovesForPiece = board[i][j].possibleMoves(this);
                    for (Position pos : possibleMovesForPiece){
                        if (pos.equals(kingPosition)){
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /**
     * Finds the position of the king for the specified color on the board.
     * This method searches the board for the king piece of the given color
     * and returns its position as a {@link Position} object.
     *
     * @param colorOfKing The color of the king to find ("white" or "black").
     * @return The position of the king as a {@link Position} object.
     */
    private Position kingPosition(String colorOfKing){
        Position returnPosition = new Position(-1, -1);
        Piece king = new King(colorOfKing, -1, -1);
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 8; j++){
                if (board[i][j] != null && board[i][j].toString().equals(king.toString())){
                    returnPosition.setPosition(i, j);
                }
            }
        }
        return returnPosition;

    }

    /**
     * Determines if the player of the specified color is in checkmate.
     * This method checks if the player cannot make any valid move
     * to escape from check. If any piece of the player can make a valid move
     * that prevents the check, the player is not in checkmate.
     *
     * @param playerColor The color of the player to check ("white" or "black").
     * @return {@code true} if the player is in checkmate, {@code false} otherwise.
     */
    public Boolean inCheckMate(String playerColor){

        Player thisPlayer = new Player(playerColor, this);
        List<Piece> thisPlayerPieces = thisPlayer.getAvailablePieces(this);
        for (Piece p : thisPlayerPieces){
            List<Position> possibleMoves = p.possibleMoves(this);
            for (Position pos : possibleMoves){
                if (isValidMove(p.getPosition().toString(), pos.toString())){
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Checks if a given pawn has reached the promotion rank and is eligible for promotion.
     * A pawn is eligible for promotion if it is on the opposite end of the board from its starting position.
     * For a white pawn, it must reach row 7, and for a black pawn, it must reach row 0.
     *
     * @param piece The piece to check for promotion.
     * @return {@code true} if the piece is a pawn and has reached the promotion rank, {@code false} otherwise.
     */
    public Boolean pawnPromotion(Piece piece){
        return piece instanceof Pawn && ((piece.getColor().equals("white") && piece.getPosition().getRowNum() == 7)
                || (piece.getColor().equals("black") && piece.getPosition().getRowNum() == 0));
    }

    /**
     * Promotes a pawn to a specified piece type (Queen, Rook, Bishop, or Knight).
     * This method is used when a pawn reaches the promotion rank and the player chooses
     * a new piece for promotion.
     *
     * @param positionString The position of the pawn to be promoted, represented as a string (e.g., "a7").
     * @param newPieceType The type of piece to promote the pawn to ("Queen", "Rook", "Bishop", or "Knight").
     * @throws IllegalArgumentException if the {@code newPieceType} is not a valid promotion piece type.
     */
    public void promotePawn(String positionString, String newPieceType){
        int[] coordinates = helperPositionStringToIntCoordinateArray(positionString);
        int row = coordinates[0];
        int col = coordinates[1];
        Piece piece = board[row][col];
        Piece newPiece = switch (newPieceType) {
            case "Queen" -> new Queen(piece.getColor(), row, col);
            case "Rook" -> new Rook(piece.getColor(), row, col);
            case "Bishop" -> new Bishop(piece.getColor(), row, col);
            case "Knight" -> new Knight(piece.getColor(), row, col);
            default -> throw new IllegalArgumentException("Invalid piece for promotion");
        };
        board[row][col] = newPiece;
    }

    /**
     * Moves a piece from its current position to a new position on the board.
     * If the new position contains a piece of the same color, the move is canceled with an error message.
     * If the new position contains an opponent's piece, the opponent's piece is captured.
     *
     * @param oldPositionString The position of the piece to be moved, represented as a string (e.g., "a2").
     * @param newPositionString The target position for the piece, represented as a string (e.g., "a3").
     */
    public void movePiece(String oldPositionString, String newPositionString){

        int[] oldCoordinates;
        oldCoordinates = helperPositionStringToIntCoordinateArray(oldPositionString);
        int oldRow = oldCoordinates[0];
        int oldCol = oldCoordinates[1];
        Piece movingPiece = board[oldRow][oldCol];

        int[] newCoordinates;
        newCoordinates = helperPositionStringToIntCoordinateArray(newPositionString);
        int newRow = newCoordinates[0];
        int newCol = newCoordinates[1];

        if (board[newRow][newCol] != null){
            Piece blockingPiece = board[newRow][newCol];
            if (Objects.equals(movingPiece.getColor(), blockingPiece.getColor())){
                System.out.println("Friendly Fire, Try again.\n");
                return;
            }
            else{
                System.out.println("\n" + movingPiece + " attacks " + blockingPiece + "!!!\n");
                board[newRow][newCol] = null;
            }
        }

        this.board[newRow][newCol] = movingPiece;
        this.board[oldRow][oldCol] = null;
        movingPiece.getPosition().setPosition(newRow, newCol);
        movingPiece.hasMoved(true);
    }

    /**
     * Retrieves the piece at the specified position on the board.
     *
     * @param rowNum The row number of the position (0-based index).
     * @param colNum The column number of the position (0-based index).
     * @return The {@link Piece} located at the given position, or {@code null} if no piece is present.
     */
    public Piece getPieceInPosition(int rowNum, int colNum){
        return this.board[rowNum][colNum];
    }

    /**
     * Retrieves the piece at the specified position on the board.
     *
     * @param position The {@link Position} object representing the position on the board.
     * @return The {@link Piece} located at the given position, or {@code null} if no piece is present.
     */
    public Piece getPieceInPosition(Position position){
        return this.board[position.getRowNum()][position.getColNum()];
    }

    /**
     * Retrieves the piece at the specified position on the board.
     *
     * @param positionString A string representing the position in standard chess notation (e.g., "A1", "E5").
     * @return The {@link Piece} located at the given position, or {@code null} if no piece is present.
     * @throws IllegalArgumentException if the provided position string is invalid or does not represent a valid position on the board.
     */
    public Piece getPieceInPosition(String positionString){
        int[] coordinates;
        coordinates = helperPositionStringToIntCoordinateArray(positionString);
        return this.board[coordinates[0]][coordinates[1]];
    }

    /**
     * Converts a position string in standard chess notation to a 2D array of board coordinates.
     * <p>
     * This method assumes the position string is in the form of a letter (representing a column) followed by a number
     * (representing a row) according to the standard chessboard notation (e.g., "A1", "E5").
     * The method maps the column letters ('a' through 'h') to integers (0 through 7) and the row numbers ('1' through '8')
     * to integers (0 through 7).
     * </p>
     *
     * @param positionString The position in chess notation (e.g., "a1", "e5").
     * @return An array of two integers: the row number and the column number corresponding to the position on the chessboard.
     *         The first element of the array is the row number, and the second is the column number (both are zero-indexed).
     * @throws IllegalArgumentException if the positionString is not valid (e.g., not a valid chess notation or out of bounds).
     */
    private int[] helperPositionStringToIntCoordinateArray(String positionString){
        int[] returnArray = new int[2];
        int rowNum;
        int colNum;

        rowNum = switch (positionString.charAt(1)) {
            case '2' -> 1;
            case '3' -> 2;
            case '4' -> 3;
            case '5' -> 4;
            case '6' -> 5;
            case '7' -> 6;
            case '8' -> 7;
            default -> 0;
        };

        colNum = switch (positionString.charAt(0)) {
            case 'b' -> 1;
            case 'c' -> 2;
            case 'd' -> 3;
            case 'e' -> 4;
            case 'f' -> 5;
            case 'g' -> 6;
            case 'h' -> 7;
            default -> 0;
        };
        returnArray[0] = rowNum;
        returnArray[1] = colNum;
        return returnArray;
    }

    /**
     * Resets the chessboard to its initial configuration.
     */
    public void resetBoard() {
        Initialize();  // Resets the board to its starting configuration
    }

}
