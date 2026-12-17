package pwr.student.tp;

public class board {
    private int black_pieces;
    private int white_pieces;
    private piece[][] board;
    private boolean is_white_turn;
    public board() {
        black_pieces = 12;
        white_pieces = 12;
        board = new piece[8][8];
        is_white_turn = true;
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
    private boolean isValidPosition(int x, int y) {
        return x >= 0 && x < 8 && y >= 0 && y < 8;
    }
    private boolean isValidTravel(int fromX, int fromY, int toX, int toY) {
        int forwardDirection = is_white_turn ? -1 : 1;
       if(0 != fromY - toY && fromY - toY <= forwardDirection * board[fromX][fromY].getRange() && Math.abs(fromX-toX) <= board[fromX][fromY].getRange()) {
           return true;
       }
       else if(fromY - toY==2 && Math.abs(fromX-toX)==2){
           int midX = (fromX + toX) / 2;
           int midY = (fromY + toY) / 2;
           if(board[midX][midY]!=null && board[midX][midY].getColor()!=board[fromX][fromY].getColor()){
                board[midX][midY].to_be_taken = true;
               return true;
           }

       }
        // single take
       return false;
    }
    public void switchTurn() {
        is_white_turn = !is_white_turn;
    }
    public boolean isWhiteTurn() {
        return is_white_turn;
    }
    public void removeTaken() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (board[i][j] != null && board[i][j].to_be_taken) {
                    if (board[i][j].getColor() == piece.Color.WHITE) {
                        white_pieces--;
                    } else {
                        black_pieces--;
                    }
                    board[i][j] = null;
                }
            }
        }
    }


    public boolean move(int fromX, int fromY, int toX, int toY) {
        if(isValidPosition(fromX, fromY) && isValidPosition(toX, toY)) {
            if (board[fromX][fromY] != null && board[toX][toY] == null) {
                if (isValidTravel(fromX, fromY, toX, toY)) {
                    //do something
                    board[toX][toY] = board[fromX][fromY];
                    board[fromX][fromY] = null;
                    
                    return true;
                }
            }
        }
        return false;
    }
}
