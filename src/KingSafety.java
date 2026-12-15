public class KingSafety {
    private final Piece[][] board;
    private final int row;
    private final int column;
    private final int originalRow;
    private final int originalColumn;
    private final PieceColor playerTurn;

    public KingSafety(Piece[][] board, int row, int column, int originalRow, int originalColumn, PieceColor playerTurn){
        this.board = board;
        this.row = row;
        this.column = column;
        this.originalRow = originalRow;
        this.originalColumn = originalColumn;
        this.playerTurn = playerTurn;
    }

    public boolean checkSafety(){
        return checkForPawns() || checkForKnights() ||
                checkDiagonals() || checkHorizontals() ||
                checkForKing();
    }

    public boolean checkCastle(){
        boolean castleValid = false;

        if(originalRow % 7 == 0 && row % 7 == 0){
            int columnIncrement;
            if(column == 2){
                columnIncrement = -1;
            } else if(column == 6){
                columnIncrement = 1;
            } else {
                return castleValid;
            }

            for(int i = originalColumn+columnIncrement; i < board.length && i >= 0; i+=columnIncrement){
                KingSafety emptySquare = new KingSafety(board, row, i, originalRow, originalColumn, playerTurn);
                PieceType checkedPiece = board[row][i].getPieceType();

                if (checkedPiece != PieceType.BLANK && checkedPiece != PieceType.ROOK) {
                    break;
                } else if(checkedPiece == PieceType.BLANK && emptySquare.checkSafety()) {
                    break;
                } else if (checkedPiece == PieceType.ROOK && !board[row][i].getIsMoved()){
                    Piece blankPiece = new Piece();
                    blankPiece.setPieceType(PieceType.BLANK);

                    board[row][originalColumn+columnIncrement] = board[row][i];
                    board[row][i] = blankPiece;
                    castleValid = true;
                    break;
                }
            }
        }

        return castleValid;
    }

    private boolean checkForPawns(){
        boolean pawnAttacks = false;
        int rowIncrement;
        int columnIncrement = 1;

        if(playerTurn == PieceColor.WHITE){
            rowIncrement = -1;
        } else {
            rowIncrement = 1;
        }

        int totalRow = rowIncrement + row;
        int totalColumn = columnIncrement + column;


        for(int i = 0; i < 2; i++){
            Piece otherPiece = board[totalRow][totalColumn];

            if(totalColumn > board[0].length){
                columnIncrement = -1;
                totalColumn = columnIncrement + column;
                continue;
            }

            if(otherPiece.getPieceType() == PieceType.PAWN && otherPiece.getPieceColor() != playerTurn){
                pawnAttacks = true;
                break;
            }

            columnIncrement = -1;
            totalColumn = columnIncrement + column;

            if(totalColumn < 0){
                break;
            }
        }


        return pawnAttacks;
    }

    private boolean checkForKnights(){
        boolean knightAttacks = false;
        int columnIncrement;

        for(int i = -2; i <= 2; i++){
            if(i == 0){
                continue;
            }

            if(i % 2 == 0){
                columnIncrement = 1;
            } else {
                columnIncrement = 2;
            }

            if(row + i < board.length && row + i >= 0){

                if(column + columnIncrement < board.length && board[row + i][column + columnIncrement].getPieceType() == PieceType.KNIGHT
                && board[row + i][column + columnIncrement].getPieceColor() != playerTurn){
                    knightAttacks = true;
                    break;
                } else if(column + (columnIncrement * -1) >= 0 && board[row + i][column + (columnIncrement * -1)].getPieceType() == PieceType.KNIGHT
                        && board[row + i][column - columnIncrement].getPieceColor() != playerTurn){
                    knightAttacks = true;
                    break;
                }
            }
        }


        return knightAttacks;
    }

    private boolean checkDiagonals(){
        return pathCalculations(PieceType.BISHOP, 1, 1) ||
                pathCalculations(PieceType.BISHOP,  1, -1) ||
                pathCalculations(PieceType.BISHOP, -1, 1) ||
                pathCalculations(PieceType.BISHOP, -1, -1);
    }

    private boolean checkHorizontals(){
        return pathCalculations(PieceType.ROOK,1, 0) ||
                pathCalculations(PieceType.ROOK,-1, 0) ||
                pathCalculations(PieceType.ROOK,0, 1) ||
                pathCalculations(PieceType.ROOK, 0, -1);
    }

    private boolean checkForKing(){
         boolean kingAttacks = false;

         for(int r = -1; r <= 1; r++){
             for(int c = -1; c <= 1; c++){
                 if(row + r >= 0 && row + r < board.length && column + c >= 0 && column + c < board[0].length){
                     Piece pieceCheck = board[row+r][column+c];

                     if(pieceCheck.getPieceType() == PieceType.KING && pieceCheck.getPieceColor() != playerTurn){
                         kingAttacks = true;
                         break;
                     }
                 }
             }
         }

        return kingAttacks;
    }

    private boolean pathCalculations(PieceType pieceCheck, int rowValue, int columnValue){
        boolean diagonalAttack = false;

        for(int i = 1; i < board.length; i++) {
            if (row + i * rowValue < board.length && column + i * columnValue < board[0].length &&
                    row + i * rowValue >= 0 && column + i * columnValue >= 0) {

                Piece diagonalPiece = board[row + i * rowValue][column + i * columnValue];

                if (diagonalPiece.getPieceColor() != playerTurn) {
                    if (diagonalPiece.getPieceType() == pieceCheck || diagonalPiece.getPieceType() == PieceType.QUEEN) {
                        diagonalAttack = true;
                        break;
                    }
                }
                if(diagonalPiece.getPieceType() != PieceType.BLANK) {
                    break;
                }
            }
        }

        return diagonalAttack;
    }
}
