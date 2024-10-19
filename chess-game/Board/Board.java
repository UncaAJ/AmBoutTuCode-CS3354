package Board;

import Pieces.*;

/**
 * Represents the chess board, containing squares and pieces.
 */
public class Board {
    // Declare the board as an instance variable so it's accessible in all methods
    private Piece[][] board;

    /**
     * Constructs a Board with the initial 8x8 setup.
     */
    public Board() {
        board = new Piece[8][8];  // Initialize the board in the constructor
        initializePieces();  // Method to place the pieces in their starting positions
    }

    /**
     * Initializes the pieces on the board in their starting positions.
     */
    private void initializePieces() {
        // Initialize pawns
        for (int i = 0; i < 8; i++) {
            board[1][i] = new Pawn("black", getPosition(i, 1));
            board[6][i] = new Pawn("white", getPosition(i, 6));
        }

        // Initialize black pieces
        board[0][0] = new Rook("black", "A8");
        board[0][1] = new Knight("black", "B8");
        board[0][2] = new Bishop("black", "C8");
        board[0][3] = new Queen("black", "D8");
        board[0][4] = new King("black", "E8");
        board[0][5] = new Bishop("black", "F8");
        board[0][6] = new Knight("black", "G8");
        board[0][7] = new Rook("black", "H8");

        // Initialize white pieces
        board[7][0] = new Rook("white", "A1");
        board[7][1] = new Knight("white", "B1");
        board[7][2] = new Bishop("white", "C1");
        board[7][3] = new Queen("white", "D1");
        board[7][4] = new King("white", "E1");
        board[7][5] = new Bishop("white", "F1");
        board[7][6] = new Knight("white", "G1");
        board[7][7] = new Rook("white", "H1");
    }

    // Utility method to convert board indices to chess notation positions
    private String getPosition(int column, int row) {
        char file = (char) ('A' + column);
        int rank = 8 - row;
        return "" + file + rank;
    }

    /**
     * Displays the current state of the board.
     */
    public void display() {
        System.out.println("  A B C D E F G H");   // Column labels for files
        System.out.println(" +----------------");  // Top border for the board

        for (int row = 0; row < 8; row++) {
            System.out.print((8 - row) + "|");    // Row labels for ranks (8 to 1)
            for (int col = 0; col < 8; col++) {
                Piece piece = board[row][col];

                if (piece != null) {
                    System.out.print(piece.getSymbol() + " ");
                    // Assuming each Piece has a `getSymbol()` method
                } else {
                    System.out.print("## ");  // Empty square representation
                }
            }
            System.out.println("|" + (8 - row)); // Right border and rank label
        }
        System.out.println(" +----------------");  // Bottom border for the board
        System.out.println("  A B C D E F G H");   // Column labels repeated at the bottom
    }

    /**
     * Returns the piece at the given row and column, or null if there is none.
     *
     * @param row the row index of the piece position
     * @param col the column index of the piece position
     * @return the piece at the specified location or null if empty
     */
    public Piece getPieceAt(int row, int col) {
        return board[row][col];
    }

    /**
     * Moves a piece on the board.
     *
     * @param piece the piece to move
     * @param newPosition the new position to move the piece to
     * @return true if the move is valid, false otherwise
     */
    public boolean movePieces(Piece piece, String newPosition) {
        int[] targetIndices = positionToIndices(newPosition);
        int targetRow = targetIndices[0];
        int targetCol = targetIndices[1];

        // Validate if the move is within bounds
        if (targetRow < 0 || targetRow >= 8 || targetCol < 0 || targetCol >= 8) {
            return false; // Out of bounds
        }

        // Check if the target square is occupied by the same color
        Piece targetPiece = board[targetRow][targetCol];
        if (targetPiece != null && targetPiece.getColor().equals(piece.getColor())) {
            return false; // Cannot move to a square occupied by own piece
        }

        // Check if the piece can move to the target position
        if (!piece.possibleMoves().contains(newPosition)) {
            return false; // Invalid move for the piece
        }

        // Move the piece
        board[targetRow][targetCol] = piece; // Move piece to target position
        board[piece.getRow()][piece.getCol()] = null; // Clear the original position
        piece.setPosition(newPosition); // Update the piece's position

        return true; // Move was successful
    }

    // Helper method: convert chess notation to board indices
    private int[] positionToIndices(String position) {
        int column = position.charAt(0) - 'A'; // Convert column (A-H) to index (0-7)
        int row = 8 - Character.getNumericValue(position.charAt(1)); // Convert row (1-8) to index (0-7)
        return new int[]{row, column}; // Returns {row, column}
    }
}
