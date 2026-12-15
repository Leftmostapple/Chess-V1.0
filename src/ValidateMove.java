public class ValidateMove {
    private static Piece currentEnPassant = null;
    private final PieceColor playerTurn;
    private final Piece[][] board;
    private final int row;
    private final int column;
    private final int originalRow;
    private final int originalColumn;

    public ValidateMove(PieceColor playerTurn, Piece[][] board, int row, int column, int originalRow, int originalColumn) {
        this.playerTurn = playerTurn;
        this.board = board;
        this.row = row;
        this.column = column;
        this.originalRow = originalRow;
        this.originalColumn = originalColumn;
    }

    /**
     * confirms moves based off piece type, current position,
     * past position and if a rule is violated or not
     *
     * @return true if move is legal; false otherwise
     */
    public boolean confirmMove() {
        Piece piece = board[originalRow][originalColumn];
        Piece otherPiece = board[row][column];
        PieceType pieceType = piece.getPieceType();
        PieceType otherPieceType = otherPiece.getPieceType();
        PieceColor pieceColor = piece.getPieceColor();
        PieceColor otherPieceColor = otherPiece.getPieceColor();
        boolean isPathClear = calculateHorizontal();
        boolean moveIsValid = false;
        boolean validSpace = false;
        boolean validOccupancy = false;
        int rowDistance = row-originalRow;
        int columnDistance = column-originalColumn;
        int absRowDistance = Math.abs(rowDistance);
        int absColumnDistance = Math.abs(columnDistance);

        if (pieceColor == playerTurn) {
            // boolean test for horizontal movements
            boolean horizontalTest = absRowDistance > 0 && absColumnDistance == 0 && isPathClear || absRowDistance == 0 && absColumnDistance > 0 && isPathClear;

            switch (pieceType) {
                    case PieceType.PAWN:

                        //gets the valid movement of squares
                        int validMove = 0;

                        if (absColumnDistance == 0) {
                            validMove = 2;

                            if (piece.getIsMoved()) {
                                validMove = 1;
                            }
                        }
                            switch (pieceColor) {
                                case PieceColor.WHITE:

                                    if (rowDistance < 0 && rowDistance >= validMove * -1 && otherPieceType == PieceType.BLANK || absColumnDistance == 1 && absRowDistance == 1 && otherPieceType != PieceType.BLANK) {
                                        if(validMove == 2){
                                            currentEnPassant = piece;
                                        } else {
                                            currentEnPassant = null;
                                        }
                                        validSpace = true;
                                    } else if(absRowDistance == 1  && board[originalRow][originalColumn-1] == currentEnPassant && board[row+1][column] == currentEnPassant
                                            || absRowDistance == 1 && board[originalRow][originalColumn+1] == currentEnPassant && board[row+1][column] == currentEnPassant){
                                        validSpace = true;
                                        currentEnPassant.setPieceType(PieceType.BLANK);
                                        currentEnPassant = null;
                                    }
                                    break;

                                case PieceColor.BLACK:
                                    if (rowDistance > 0 && rowDistance <= validMove && otherPieceType == PieceType.BLANK || absColumnDistance == 1 && absRowDistance == 1 && otherPieceType != PieceType.BLANK) {
                                        if(validMove == 2){
                                            currentEnPassant = piece;
                                        } else {
                                            currentEnPassant = new Piece();
                                        }
                                        validSpace = true;
                                    } else if(absRowDistance == 1 && board[originalRow][originalColumn-1] == currentEnPassant && board[row-1][column] == currentEnPassant
                                            || absRowDistance == 1 && board[originalRow][originalColumn+1] == currentEnPassant && board[row-1][column] == currentEnPassant){
                                        validSpace = true;
                                        currentEnPassant.setPieceType(PieceType.BLANK);
                                        currentEnPassant = null;
                                    }
                                    break;
                            }

                        if(row % 7 == 0){
                            piece.setPieceType(PieceType.QUEEN);
                        }
                    break;

                    case PieceType.KNIGHT:
                        if(absRowDistance == 2 && absColumnDistance == 1 || absRowDistance == 1 && absColumnDistance == 2){
                            validSpace = true;
                        }
                    break;

                    case PieceType.BISHOP:
                        if(absRowDistance - absColumnDistance == 0 && calculateDiagonal() && absRowDistance > 0){
                            validSpace = true;
                        }
                        break;

                    case PieceType.ROOK:
                        if(horizontalTest){
                            validSpace = true;
                        }
                        break;

                    case PieceType.QUEEN:
                        if(absRowDistance - absColumnDistance == 0 && calculateDiagonal() && absRowDistance > 0){
                            validSpace = true;

                        } else if(horizontalTest){
                            validSpace = true;
                        }
                        break;
                    case PieceType.KING:
                        KingSafety checkKing = new KingSafety(board, row, column, originalRow, originalColumn, playerTurn);
                        if(absRowDistance + absColumnDistance == 1 || absRowDistance - absColumnDistance == 0 && absRowDistance == 1){

                            if(!checkKing.checkSafety()){
                                validSpace = true;

                            }
                        } else if(row % 7 == 0){
                            if(checkKing.checkCastle() && !piece.getIsMoved()){

                                validSpace = true;
                            }
                        }
                        break;
                }

            validOccupancy = checkDestination(otherPiece, pieceColor);
        }

        if(validOccupancy && validSpace){
            moveIsValid = true;
            if(board[originalRow][originalColumn].getPieceType() != PieceType.PAWN){
                currentEnPassant = null;
            }
        }

            return moveIsValid;
        }

    /**
     * determines if the destination is blank or the piece can be captured
     *
     * @param otherPiece the current piece on destination
     * @param pieceColor the current piece's color
     * @return true if piece is blank or piece can be captured; false if otherwise
     */
        public boolean checkDestination(Piece otherPiece, PieceColor pieceColor) {
            PieceType otherPieceType = otherPiece.getPieceType();
            PieceColor otherPieceColor = otherPiece.getPieceColor();
            boolean validCapture = false;

            if(otherPieceType == PieceType.BLANK){
                validCapture = true;
            } else {
                if (pieceColor != otherPieceColor) {
                    validCapture = true;
                }
            }

            return validCapture;
        }

    /**
     * finds the row and column increments based on the destination and starting point
     *
     * @return true if check path returns true based off row and column increments; false if otherwise
     */
        public boolean calculateDiagonal(){
        int rowDistance = row-originalRow;
        int columnDistance = column-originalColumn;
        int distance = Math.abs(rowDistance);
        int rowIncrement;
        int columnIncrement;

        if(rowDistance > 0){
            rowIncrement = 1;
        } else {
            rowIncrement = -1;
        }
        if(columnDistance > 0){
            columnIncrement = 1;
        } else {
            columnIncrement = -1;
        }

        return checkPath(distance, rowIncrement, columnIncrement);
        }

    /**
     * finds the row and column increments based on the destination and starting point
     *
     * @return true if check path returns true based off row and column increments; false if otherwise
     */
        public boolean calculateHorizontal(){
            int rowDistance = row-originalRow;
            int columnDistance = column-originalColumn;
            int absRowDistance = Math.abs(rowDistance);
            int absColumnDistance = Math.abs(columnDistance);
            int distance = 0;
            int rowIncrement = 0;
            int columnIncrement = 0;

            if(rowDistance > 0){
                rowIncrement = 1;
            } else if(rowDistance < 0){
                rowIncrement = -1;
            }
            if(columnDistance > 0){
                columnIncrement = 1;
            } else if(columnDistance < 0){
                columnIncrement = -1;
            }

            if(absRowDistance > 0 && absColumnDistance == 0){
                distance = absRowDistance;
            } else if(absRowDistance == 0 && absColumnDistance > 0){
                distance = absColumnDistance;
            }

            return checkPath(distance, rowIncrement, columnIncrement);
        }

    /**
     * checks if horizontal or diagonal path is clear using row/column increments
     *
     * @param distance the distance between beginning and destination
     * @param rowIncrement the amount the row increases or decreases every movement
     * @param columnIncrement the amount the column increases or decreases every movement
     * @return true if the no pieces are inside the path; false if not
     */
        private boolean checkPath(int distance, int rowIncrement, int columnIncrement){
        boolean isPathClear = true;

            int k = originalRow;
            int j = originalColumn;

            for(int i = 0; i < distance-1; i++){
                k += rowIncrement;
                j += columnIncrement;

                if (k >= 0 && j  >= 0 && k < board.length && j < board[k].length ) {

                    if (board[k][j].getPieceType() != PieceType.BLANK) {
                        isPathClear = false;
                        break;
                    }
                } else {
                    break;
                }
            }

        return isPathClear;
        }
    }