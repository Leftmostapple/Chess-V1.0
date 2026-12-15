public class MoveController {
    private static PieceColor playerTurn = PieceColor.WHITE;
    private static Piece selectedPiece = new Piece(PieceType.BLANK, PieceColor.BLANK);
    private static int originalRow;
    private static int originalColumn;

    /**
     * handles the chessboard square click and validates attempted moves
     *
     * @param board the current logical chessboard
     * @param targetRow the row of the clicked square
     * @param targetColumn the column of the clicked square
     * @return the board after processing the click
     */
    public Piece[][] handleSquareClick(Piece[][] board, int targetRow, int targetColumn){
        ValidateMove moveValidator = new ValidateMove(playerTurn, board, targetRow, targetColumn, originalRow, originalColumn);
        Piece targetPiece = board[targetRow][targetColumn];

        if(selectedPiece.getPieceType() == PieceType.BLANK)
        {
            selectedPiece = board[targetRow][targetColumn];
            originalRow = targetRow;
            originalColumn = targetColumn;
        }
        else if(selectedPiece.getPieceType() != PieceType.BLANK && targetPiece.getPieceColor() != playerTurn){

            boolean isValidMove = moveValidator.confirmMove();

            if(isValidMove){
                Piece blankPiece = new Piece();
                blankPiece.setPieceType(PieceType.BLANK);

                board[targetRow][targetColumn] = selectedPiece;
                board[originalRow][originalColumn] = blankPiece;
                selectedPiece.setPieceMoved();

                selectedPiece = new Piece(PieceType.BLANK, PieceColor.BLANK);

                if (playerTurn == PieceColor.WHITE) {
                    playerTurn = PieceColor.BLACK;
                } else {
                    playerTurn = PieceColor.WHITE;
                }
            }

        } else if(selectedPiece.getPieceType() != PieceType.BLANK && targetPiece.getPieceColor() == playerTurn){
            selectedPiece = board[targetRow][targetColumn];
            originalRow = targetRow;
            originalColumn = targetColumn;

        }

        return board;
    }
}