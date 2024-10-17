
import java.util.Scanner;
import Board.Board;
import Pieces.Piece;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Board board = new Board();

        while (true) {
            board.display(); // Display the current state of the board
            System.out.println("Enter your move in the format 'E2 E4': ");
            String move = scanner.nextLine().toUpperCase();

            // Simple format validation
            if (!move.matches("[A-H][1-8] [A-H][1-8]")) {
                System.out.println("Invalid move format. Please try again.");
                continue;
            }

            // Split the move into start and target positions
            String[] positions = move.split(" ");
            String startPos = positions[0];
            String targetPos = positions[1];

            // Find the piece at the starting position
            int[] startIndices = positionToIndices(startPos);
            Piece piece = board.getPieceAt(startIndices[0], startIndices[1]);

            if (piece == null) {
                System.out.println("No piece at starting position. Please try again.");
                continue;
            }

            // Attempt to move the piece
            boolean moveSuccessful = board.movePieces(piece, targetPos);
            if (!moveSuccessful) {
                System.out.println("Invalid move for the piece. Please try again.");
            } else {
                System.out.println("Move successful.");
            }
        }
    }

    // Helper method: convert chess notation to board indices
    private static int[] positionToIndices(String position) {
        int column = position.charAt(0) - 'A';
        int row = 8 - Character.getNumericValue(position.charAt(1));
        return new int[]{row, column};
    }
}
