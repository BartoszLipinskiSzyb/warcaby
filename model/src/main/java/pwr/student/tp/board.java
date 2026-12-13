package pwr.student.tp;

public class board {
    private int black_pieces;
    private int white_pieces;
    private piece[][] board;
    public board() {
        black_pieces = 12;
        white_pieces = 12;
        board = new piece[8][8];
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if ((i + j) % 2 == 1) {
                    if (i < 3) {
                        board[i][j] = new pawn(piece.Color.BLACK);
                    } else if (i > 4) {
                        board[i][j] = new pawn(piece.Color.WHITE);
                    }
                }
            }
        }
    }
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (board[i][j] != null) {
                    sb.append(board[i][j].getTextValue());
                } else {
                    sb.append(".");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }
    public int getBlackPieces() {
        return black_pieces;
    }
    public int getWhitePieces() {
        return white_pieces;
    }
    public void move(int fromX, int fromY, int toX, int toY) {
        if (board[fromX][fromY] != null && board[toX][toY] == null) {
            board[toX][toY] = board[fromX][fromY];
            board[fromX][fromY] = null;
        }
        else {
            throw new IllegalArgumentException("Invalid move");
        }
    }
    
}
