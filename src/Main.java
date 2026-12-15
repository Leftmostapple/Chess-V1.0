import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JButton startButton;

        VisualBoard visualBoard = new VisualBoard();
        MoveController moveController = new MoveController();
        startButton = visualBoard.createStartScreen();

        // Creates Chess Board when start button is pressed
        startButton.addActionListener(e ->{
            visualBoard.createChessBoard();

            LogicBoard logicBoard = new LogicBoard();
            Piece[][] board = logicBoard.setupBoard();
            visualBoard.updateChessBoard(board);

            JButton[][] chessSquares = visualBoard.getChessSquares();

            // Delegate square clicks to the move controller
            for(int row = 0; row < chessSquares.length; row++){
                for(int column = 0; column < chessSquares[row].length; column++){

                    // captures each square's coordinates for event listener
                    int clickedRow = row;
                    int clickedColumn = column;
                   

                    chessSquares[row][column].addActionListener(n -> {

                        visualBoard.updateChessBoard(moveController.handleSquareClick(board, clickedRow, clickedColumn));

                    });
                }
            }
        });
    }
}