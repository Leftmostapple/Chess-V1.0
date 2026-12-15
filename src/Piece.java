public class Piece {
    private PieceType pieceType;
    private PieceColor pieceColor;
    private boolean isMoved = false;

    public Piece(){}
    public Piece(PieceType pieceType, PieceColor pieceColor){
        this.pieceType = pieceType;
        this.pieceColor = pieceColor;
    }

    public void setPieceType(PieceType pieceType){
        this.pieceType = pieceType;
    }
    public void setPieceColor(PieceColor pieceColor){
        this.pieceColor = pieceColor;
    }
    public void setPieceMoved(){this.isMoved = true; }

    public boolean getIsMoved(){ return isMoved; }
    public PieceType getPieceType(){
        return pieceType;
    }

    public PieceColor getPieceColor(){
        return pieceColor;
    }
}
