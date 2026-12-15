import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VisualBoard {
    private final ImageIcon whitePawn;
    private final ImageIcon blackPawn;
    private final ImageIcon whiteKnight;
    private final ImageIcon blackKnight;
    private final ImageIcon whiteBishop;
    private final ImageIcon blackBishop;
    private final ImageIcon whiteRook;
    private final ImageIcon blackRook;
    private final ImageIcon whiteQueen;
    private final ImageIcon blackQueen;
    private final ImageIcon whiteKing;
    private final ImageIcon blackKing;

    JFrame startFrame = new JFrame();
    JFrame chessFrame = new JFrame();

    JButton[][] chessSquares = new JButton[8][8];


    public JButton[][] getChessSquares(){
        return chessSquares;
    }
    public VisualBoard(){
        whitePawn = loadPieceImage("images/white_pawn.png");
        blackPawn = loadPieceImage("images/black_pawn.png");

        whiteKnight = loadPieceImage("images/white_knight.png");
        blackKnight = loadPieceImage("images/black_knight.png");

        whiteBishop = loadPieceImage("images/white_bishop.png");
        blackBishop = loadPieceImage("images/black_bishop.png");

        whiteRook = loadPieceImage("images/white_rook.png");
        blackRook = loadPieceImage("images/black_rook.png");

        whiteQueen = loadPieceImage("images/white_queen.png");
        blackQueen = loadPieceImage("images/black_queen.png");

        whiteKing = loadPieceImage("images/white_king.png");
        blackKing = loadPieceImage("images/black_king.png");
    }

    private ImageIcon loadPieceImage(String path){
        ImageIcon original = new ImageIcon(path);
        Image resized = original.getImage().getScaledInstance(64, 64, Image.SCALE_SMOOTH);
        return new ImageIcon(resized);
    }
    public JButton createStartScreen(){
        JPanel topStartPanel = new JPanel();
        JPanel centerStartPanel = new JPanel();
        JPanel bottomStartPanel = new JPanel();
        JButton startButton = new JButton();
        JLabel titleText = new JLabel();

        startFrame.setSize(800, 800);
        startFrame.setTitle("Chess Start Screen");

        startFrame.add(topStartPanel, BorderLayout.NORTH);
        startFrame.add(centerStartPanel, BorderLayout.CENTER);

        startFrame.add(bottomStartPanel, BorderLayout.SOUTH);
        centerStartPanel.setLayout(new GridBagLayout());
        topStartPanel.setLayout(new GridBagLayout());

        topStartPanel.setPreferredSize(new Dimension(250, 250));
        centerStartPanel.setPreferredSize(new Dimension(300, 300));
        bottomStartPanel.setPreferredSize(new Dimension(250, 250));

        //Top start panel configuration
        topStartPanel.setBackground(Color.DARK_GRAY);
        topStartPanel.add(titleText);
        titleText.setText("Chess Project");
        titleText.setSize(250, 250);
        titleText.setFont(titleText.getFont().deriveFont(Font.BOLD, 100f));

        // Center start panel configuration
        centerStartPanel.add(startButton);
        centerStartPanel.setBackground(Color.GRAY);
        startButton.setPreferredSize(new Dimension(200, 100));
        startButton.setText("Start");
        startButton.setFont(startButton.getFont().deriveFont(Font.BOLD, 30f));

        //Botton start panel configuration
        bottomStartPanel.setBackground(Color.DARK_GRAY);

        startFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        startFrame.setVisible(true);

        return startButton;
    }

   public JButton[][] createChessBoard(){
        JPanel titlePanel = new JPanel();
        JPanel chessPanel = new JPanel();
        JPanel bottomOverlayPanel = new JPanel();
        JPanel eastOverLayPanel = new JPanel();
        JPanel westOverlayPanel = new JPanel();
        JPanel chessWrapperPanel = new JPanel();
        chessWrapperPanel.setLayout(new GridBagLayout());

        //Chess Panel Configuration
        chessPanel.setPreferredSize(new Dimension(580, 580));
        chessPanel.setLayout(new GridLayout(8,8));
        //

        startFrame.dispose();

        //set layout of chess frame
        chessFrame.setTitle("Chess");
        chessFrame.setSize(1000, 1000);
        chessFrame.add(titlePanel, BorderLayout.NORTH);
        chessFrame.add(chessWrapperPanel, BorderLayout.CENTER);
        chessWrapperPanel.add(chessPanel);
        chessFrame.add(bottomOverlayPanel, BorderLayout.SOUTH);
        chessFrame.add(eastOverLayPanel, BorderLayout.EAST);
        chessFrame.add(westOverlayPanel, BorderLayout.WEST);

        //set dimensions of panels
        titlePanel.setPreferredSize(new Dimension(100, 100));
        bottomOverlayPanel.setPreferredSize(new Dimension(100, 100));
        eastOverLayPanel.setPreferredSize(new Dimension(202, 100));
        westOverlayPanel.setPreferredSize(new Dimension(202, 100));

        //set colors of panels
       titlePanel.setBackground(new Color(101, 67, 33));
       bottomOverlayPanel.setBackground(new Color(101, 67, 33));
       eastOverLayPanel.setBackground(new Color(70, 50, 33));
       westOverlayPanel.setBackground(new Color(70, 50, 33));

        chessFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        int alter = 0;

        for(int i = 0; i < chessSquares.length; i++){
            for(int j = 0; j < chessSquares[i].length; j++){
                JButton chessSquare = new JButton();
                chessSquare.setBorderPainted(false);
                chessPanel.add(chessSquare);
                chessSquares[i][j] = chessSquare;

                //alternates colors
                if(alter % 2 == 0){
                    alter++;
                    Color chessColor = new Color(235, 216, 190);
                    chessSquare.setBackground(chessColor);
                } else {
                    alter++;
                    Color chessColor = new Color(166, 124, 96);
                    chessSquare.setBackground(chessColor);
                }

                Color originalColor = chessSquare.getBackground();

                chessSquare.addMouseListener(new MouseAdapter(){

                    @Override
                    public void mouseClicked(MouseEvent e){
                        chessSquare.setBackground(new Color(245, 225, 160));
                    }

                    @Override
                    public void mouseExited(MouseEvent e){
                        chessSquare.setBackground(originalColor);
                    }
                });


            }
            alter++;
        }

        chessFrame.setVisible(true);
        return chessSquares;
    }

    public void updateChessBoard(Piece[][] chessBoard){
        for(int i = 0; i < chessBoard.length; i++){
            for(int j = 0; j < chessBoard[i].length; j++){

                chessSquares[i][j].setFocusPainted(false);
                switch(chessBoard[i][j].getPieceType()){
                    case PAWN:
                        switch(chessBoard[i][j].getPieceColor()){
                            case WHITE:
                                chessSquares[i][j].setIcon(whitePawn);
                                break;
                            case BLACK:
                                chessSquares[i][j].setIcon(blackPawn);
                                break;
                        }
                        break;
                    case KNIGHT:
                        switch(chessBoard[i][j].getPieceColor()){
                            case WHITE:
                                chessSquares[i][j].setIcon(whiteKnight);
                                break;
                            case BLACK:
                                chessSquares[i][j].setIcon(blackKnight);
                                break;
                        }
                        break;

                    case BISHOP:
                        switch(chessBoard[i][j].getPieceColor()){
                            case WHITE:
                                chessSquares[i][j].setIcon(whiteBishop);
                                break;
                            case BLACK:
                                chessSquares[i][j].setIcon(blackBishop);
                                break;
                        }
                        break;

                    case ROOK:
                        switch(chessBoard[i][j].getPieceColor()){
                            case WHITE:
                                chessSquares[i][j].setIcon(whiteRook);
                                break;
                            case BLACK:
                                chessSquares[i][j].setIcon(blackRook);
                                break;
                        }
                        break;

                    case QUEEN:
                        switch(chessBoard[i][j].getPieceColor()){
                            case WHITE:
                                chessSquares[i][j].setIcon(whiteQueen);
                                break;
                            case BLACK:
                                chessSquares[i][j].setIcon(blackQueen);
                                break;
                        }
                        break;

                    case KING:
                        switch(chessBoard[i][j].getPieceColor()){
                            case WHITE:
                                chessSquares[i][j].setIcon(whiteKing);
                                break;
                            case BLACK:
                                chessSquares[i][j].setIcon(blackKing);
                                break;
                        }
                        break;

                    default:
                        chessSquares[i][j].setIcon(null);
                }
            }
        }
    }
}