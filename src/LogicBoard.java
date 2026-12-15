public class LogicBoard {

    //Initializes the chessboard using Forsyth-Edwards Notation (FEN)
    public Piece[][] setupBoard(){
        Piece[][] logicBoard = new Piece[8][8];
        String fenPosition = "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR";

        int boardPosition = 0;

        for(int i = 0; i < fenPosition.length(); i++){
            char fenChar = fenPosition.charAt(i);

            // Convert the linear FEN position into board coordinates
            int row = boardPosition / 8;
            int column = boardPosition % 8;

            if(Character.isAlphabetic(fenChar)){
                Piece newPiece = new Piece();
                initializePiece(fenChar, newPiece);
                logicBoard[row][column] = newPiece;

                boardPosition++;

            } else if(Character.isDigit(fenChar)){
                int count = Character.getNumericValue(fenChar);

                for(int j = 0; j < count; j++){
                    row = boardPosition / 8;
                    column = boardPosition % 8;

                    Piece newPiece = new Piece();
                    newPiece.setPieceType(PieceType.BLANK);
                    newPiece.setPieceColor(PieceColor.BLANK);
                    logicBoard[row][column] = newPiece;

                    boardPosition++;
                }
            }
        }

        return logicBoard;
    }

    /**
     * Initializes a chess piece based on its FEN character
     *
     * @param pieceCharacter the character representing the piece
     * @param newPiece the piece object to initialize
     */
    public static void initializePiece(char pieceCharacter, Piece newPiece){

        if(Character.isUpperCase(pieceCharacter)){
            newPiece.setPieceColor(PieceColor.WHITE);
        } else {
            newPiece.setPieceColor(PieceColor.BLACK);
        }

        char pieceType = Character.toUpperCase(pieceCharacter);

        switch (pieceType) {
            case 'P':
                newPiece.setPieceType(PieceType.PAWN);
                break;

            case 'N':
                newPiece.setPieceType(PieceType.KNIGHT);
                break;

            case 'B':
                newPiece.setPieceType(PieceType.BISHOP);
                break;

            case 'R':
                newPiece.setPieceType(PieceType.ROOK);
                break;

            case 'Q':
                newPiece.setPieceType(PieceType.QUEEN);
                break;

            case 'K':
                newPiece.setPieceType(PieceType.KING);
                break;
            default:
                newPiece.setPieceType(PieceType.BLANK);
        };
    }
}