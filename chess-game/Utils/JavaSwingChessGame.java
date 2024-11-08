package Utils;

import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import java.awt.*;
import Board.Board;
import Pieces.Piece;
import Utils.Position.Position;

public class JavaSwingChessGame {

    //Create JFrame to hold the Chess Game
    private final JFrame mainFrame;
    private final JFrame pawnPromotionFrame;
    private JLabel top_text;
    private final Board gameBoard;
    private final Player whitePlayer;
    private final Player blackPlayer;
    private Player currentPlayer;
    private static final int ROWS = 8;
    private static final int COLS = 8;
    private final JPanel[][] gameBoardSquares = new JPanel[ROWS][COLS];
    private JPanel selectedPanel = null;
    private Piece selectedPiece = null;
    private Piece previousPiece = null;
    private List<Position> movementSquares = null;

    // Create timer for blinking squares.
    private Timer blinkTimer;
    private boolean isYellow = true;

    // Unicode representations of chess pieces used for the GUI.
    private static final String[] UNICODE_PIECES = {
            "♔", "♕", "♖", "♗", "♘", "♙",
            "♚", "♛", "♜", "♝", "♞", "♟"
    };

    // The color for light and dark squares on the chessboard.
    private final Color lightColor = new Color(240, 217, 181);
    private final Color darkColor = new Color(181, 136, 99);

    /**
     * Constructor for the JavaSwingChessGame class.
     * Initializes the game board, players, and main game components,
     * including the main frame, chessboard panel, top panel, and pawn promotion frame.
     */
    public JavaSwingChessGame() {
        gameBoard = new Board();
        whitePlayer = new Player("white", gameBoard);
        blackPlayer = new Player("black", gameBoard);
        currentPlayer = whitePlayer;

        mainFrame = createMainFrame();
        JPanel boardPanel = createBoardPanel();
        JPanel topPanel = createTopPanel();

        mainFrame.add(boardPanel, BorderLayout.CENTER);
        mainFrame.add(topPanel, BorderLayout.NORTH);

        pawnPromotionFrame = createPawnPromotionFrame();
    }

    /**
     * Starts the chess game by making the main frame visible.
     */
    public void start() {
        makeFrameVisible(mainFrame);
    }

    /**
     * Creates and initializes the main game frame.
     *
     * @return A JFrame object representing the main game window.
     */
    private JFrame createMainFrame() {
        JFrame frame = new JFrame("Chess Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        return frame;
    }

    /**
     * Creates and initializes the chessboard panel, which consists of a grid of squares.
     * Each square is represented by a JPanel and contains a JLabel to display the corresponding piece.
     * The method sets the background color for alternating squares, adds borders,
     * and sets up mouse listeners for interaction.
     *
     * @return A JPanel representing the chessboard with interactive squares.
     */
    private JPanel createBoardPanel() {
        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(ROWS, COLS));
        boardPanel.setPreferredSize(new Dimension(400, 400));

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                JPanel panel = new JPanel();
                JLabel square = new JLabel(getPieceUnicode(i, j));
                adjustPieceLabel(square);
                panel.add(square);
                panel.setBackground((i + j) % 2 == 0 ? lightColor : darkColor);
                panel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                final int finalI = i;
                final int finalJ = j;
                panel.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        handleMouseClick(finalI, finalJ, panel);
                    }
                });

                gameBoardSquares[i][j] = panel;
                boardPanel.add(panel);
            }
        }

        return boardPanel;
    }

    /**
     * Creates the top panel that displays the current player's turn.
     * The panel contains a JLabel showing the current player's color.
     *
     * @return A JPanel with a JLabel indicating the current player's turn.
     */
    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel();
        top_text = new JLabel(currentPlayer.getColor() + " turn!");
        topPanel.add(top_text);
        return topPanel;
    }

    /**
     * Creates a JFrame for the pawn promotion dialog, which allows the player to choose
     * a piece for pawn promotion. The frame contains a panel with buttons for each promotion option.
     *
     * @return A JFrame for the pawn promotion dialog.
     */
    private JFrame createPawnPromotionFrame() {
        JFrame pawnPromotionFrame = new JFrame("Pawn Promotion!");
        pawnPromotionFrame.setLayout(new BorderLayout());

        JPanel pawnPromotionPanel = createPawnPromotionPanel();
        pawnPromotionFrame.add(pawnPromotionPanel, BorderLayout.CENTER);
        return pawnPromotionFrame;
    }

    /**
     * Creates a JPanel for the pawn promotion options, where the player can choose
     * a piece for pawn promotion. The panel contains buttons for each of the promotion options:
     * Queen, Rook, Bishop, and Knight.
     *
     * @return A JPanel containing buttons for the pawn promotion options.
     */
    private JPanel createPawnPromotionPanel() {
        JPanel pawnPromotionPanel = new JPanel();
        pawnPromotionPanel.setLayout(new GridLayout(1, 4));
        pawnPromotionPanel.setPreferredSize(new Dimension(325, 100));

        pawnPromotionPanel.add(makePawnPromoButton("Queen"));
        pawnPromotionPanel.add(makePawnPromoButton("Rook"));
        pawnPromotionPanel.add(makePawnPromoButton("Bishop"));
        pawnPromotionPanel.add(makePawnPromoButton("Knight"));

        return pawnPromotionPanel;
    }

    /**
     * Creates a JButton for a pawn promotion choice. The button is labeled with the
     * provided choice (e.g., "Queen", "Rook", etc.) and an action listener is
     * added to handle the promotion action when the button is clicked.
     *
     * @param choice The promotion piece choice, such as "Queen", "Rook", "Bishop", or "Knight".
     * @return A JButton configured for the specified pawn promotion choice.
     */
    private JButton makePawnPromoButton(String choice) {
        JButton button = new JButton(choice);
        ActionListener listener = new pawnPromoButtonListener(choice);
        button.addActionListener(listener);
        return button;
    }

    /**
     * This class listens for action events on pawn promotion buttons. When a button
     * is clicked, it promotes the pawn to the selected piece (e.g., Queen, Rook, etc.)
     * and updates the game board with the new piece representation.
     */
    class pawnPromoButtonListener implements ActionListener {
        private final String choice;

        public pawnPromoButtonListener(String aChoice) {
            choice = aChoice;
        }

        public void actionPerformed(ActionEvent event) {
            gameBoard.promotePawn(previousPiece.getPosition().toString(), choice);
            String piece_unicode = convertPieceToUnicode(choice, previousPiece.getColor());
            Position previousPos = previousPiece.getPosition();
            int x = previousPos.getRowNum();
            int y = previousPos.getColNum();

            JLabel label = (JLabel) gameBoardSquares[x][y].getComponent(0);
            label.setText(piece_unicode);
        }
    }

    /**
     * Handles a mouse click on a square of the chessboard. It performs the necessary
     * actions based on whether a piece is selected and if the move is valid. This includes
     * highlighting possible moves, moving pieces, handling pawn promotion, checking for checkmate,
     * and updating the current player's turn.
     *
     * @param row The row index of the clicked square.
     * @param col The column index of the clicked square.
     * @param clickedPanel The JPanel representing the clicked square.
     */
    private void handleMouseClick(int row, int col, JPanel clickedPanel) {
        Color babyBlue = new Color(173, 216, 230);
        Color yellow = Color.YELLOW;

        Piece clickedPiece = null;
        if (gameBoard.getPieceInPosition(row, col) != null) {
            clickedPiece = gameBoard.getPieceInPosition(row, col);
        }

        if (selectedPanel == null) {
            // First selection: highlight the selected piece and potential moves
            if (clickedPiece != null && clickedPiece.getColor().equals(currentPlayer.getColor())) {
                selectedPanel = clickedPanel;
                selectedPiece = clickedPiece;
                clickedPanel.setBorder(BorderFactory.createLineBorder(babyBlue, 3, true));
                movementSquares = clickedPiece.possibleMoves(gameBoard);

                // Set up the Timer to blink yellow squares for possible moves
                blinkTimer = new Timer(500, _ -> {
                    for (Position pos : movementSquares) {
                        JPanel panel = gameBoardSquares[pos.getRowNum()][pos.getColNum()];
                        if (isYellow) {
                            panel.setBorder(BorderFactory.createLineBorder(yellow, 3, true));
                        } else {
                            panel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                        }
                    }
                    isYellow = !isYellow;
                });
                blinkTimer.start();
            }
        } else {
            Position oldPos = selectedPiece.getPosition();
            Position newPos = new Position(row, col);

            if (selectedPanel != clickedPanel && gameBoard.isValidMove(oldPos.toString(), newPos.toString())) {
                if (blinkTimer != null) {
                    blinkTimer.stop();
                    resetMovementSquareBorders();
                    blinkTimer = null;
                }

                gameBoard.movePiece(oldPos.toString(), newPos.toString());
                String gamePiece = ((JLabel) selectedPanel.getComponent(0)).getText();

                ((JLabel) selectedPanel.getComponent(0)).setText("");
                ((JLabel) clickedPanel.getComponent(0)).setText(gamePiece);
                adjustPieceLabel((JLabel) clickedPanel.getComponent(0));

                if (gameBoard.pawnPromotion(selectedPiece)) {
                    previousPiece = selectedPiece;
                    makeFrameVisible(pawnPromotionFrame);
                }

                if (gameBoard.inCheckMate(currentPlayer.getColor())) {
                    top_text.setText("CheckMate! " + currentPlayer.getColor() + " WINS!!!");
                    restartGame();
                } else {
                    switchPlayer();
                    top_text.setText(currentPlayer.getColor() + " turn!");
                }
            }

            if (blinkTimer != null) {
                blinkTimer.stop();
                resetMovementSquareBorders();
                blinkTimer = null;
            }

            selectedPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            selectedPanel = null;
            selectedPiece = null;
            movementSquares = null;
        }
    }

    /**
     * Resets the borders of all squares that were highlighted as potential movement squares
     * for the currently selected piece. The border is set back to its original black color.
     */
    private void resetMovementSquareBorders() {
        for (Position pos : movementSquares) {
            gameBoardSquares[pos.getRowNum()][pos.getColNum()].setBorder(BorderFactory.createLineBorder(Color.BLACK));
        }
    }

    /**
     * Resets the game board to its initial state, repositions all pieces, and updates
     * the UI to reflect the changes. It also sets the current player to white and prepares
     * the board squares for interaction by adding mouse listeners to each square.
     */
    private void restartGame() {
        gameBoard.resetBoard();
        whitePlayer.getAvailablePieces(gameBoard);
        blackPlayer.getAvailablePieces(gameBoard);
        currentPlayer = whitePlayer;

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                gameBoardSquares[i][j].setBackground((i + j) % 2 == 0 ? lightColor : darkColor);
                gameBoardSquares[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));

                JLabel label = (JLabel) gameBoardSquares[i][j].getComponent(0);
                label.setText(getPieceUnicode(i, j));
            }
        }

        top_text.setText(currentPlayer.getColor() + " turn!");

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                final int finalI = i;
                final int finalJ = j;
                gameBoardSquares[i][j].addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        handleMouseClick(finalI, finalJ, gameBoardSquares[finalI][finalJ]);
                    }
                });
            }
        }
    }

    /**
     * Makes the specified JFrame visible by packing its components,
     * centering it on the screen, and setting its visibility to true.
     *
     * @param frame the JFrame to be made visible
     */
    private void makeFrameVisible(JFrame frame) {
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /**
     * Adjusts the appearance of the given JLabel by setting its font,
     * horizontal and vertical alignment to properly display chess piece symbols.
     *
     * @param label the JLabel to be adjusted
     */
    private void adjustPieceLabel(JLabel label) {
        label.setFont(new Font("Serif", Font.PLAIN, 30));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setVerticalAlignment(SwingConstants.CENTER);
    }

    /**
     * Converts the given piece type and color into its corresponding Unicode symbol.
     *
     * @param choice the type of piece to convert (e.g., "Queen", "Rook", "Bishop", "Knight")
     * @param color the color of the piece (either "white" or "black")
     * @return the Unicode symbol representing the chess piece
     */
    private String convertPieceToUnicode(String choice, String color) {
        return switch (choice) {
            case "Queen" -> color.equals("white") ? UNICODE_PIECES[1] : UNICODE_PIECES[7];
            case "Rook" -> color.equals("white") ? UNICODE_PIECES[2] : UNICODE_PIECES[8];
            case "Bishop" -> color.equals("white") ? UNICODE_PIECES[3] : UNICODE_PIECES[9];
            case "Knight" -> color.equals("white") ? UNICODE_PIECES[4] : UNICODE_PIECES[10];
            default -> "";
        };
    }

    /**
     * Switches the current player to the opposite player.
     * If the current player is white, it switches to black, and vice versa.
     */
    private void switchPlayer() {
        currentPlayer = currentPlayer == whitePlayer ? blackPlayer : whitePlayer;
    }

    /**
     * Returns the Unicode representation of the piece at the specified board position.
     *
     * @param row The row index of the board position.
     * @param col The column index of the board position.
     * @return The Unicode character representing the piece at the given position,
     *         or an empty string if there is no piece at that position.
     */
    private String getPieceUnicode(int row, int col) {
        Piece piece = gameBoard.getPieceInPosition(row, col);
        if (piece != null) {
            return switch (piece.getClass().getSimpleName()) {
                case "King" -> piece.getColor().equals("white") ? UNICODE_PIECES[0] : UNICODE_PIECES[6];
                case "Queen" -> piece.getColor().equals("white") ? UNICODE_PIECES[1] : UNICODE_PIECES[7];
                case "Rook" -> piece.getColor().equals("white") ? UNICODE_PIECES[2] : UNICODE_PIECES[8];
                case "Bishop" -> piece.getColor().equals("white") ? UNICODE_PIECES[3] : UNICODE_PIECES[9];
                case "Knight" -> piece.getColor().equals("white") ? UNICODE_PIECES[4] : UNICODE_PIECES[10];
                case "Pawn" -> piece.getColor().equals("white") ? UNICODE_PIECES[5] : UNICODE_PIECES[11];
                default -> "";
            };
        } else {
            return "";
        }
    }
}
