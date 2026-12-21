package pwr.student.tp;

public class board {
    enum Color {
        WHITE, BLACK
    }
    private move[] possible_moves;
    private Color current_turn;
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
    public move[] setPossibleMoves()
    {
        move[] takes = new move[32];
        move[] non_takes = new move[32];
        int takes_index = 0;
        int non_takes_index = 0;
        for(int i=0;i<8;i++)
        {
            for(int j=0;j<8;j++)
            {
                if(board[i][j]!=null && String.valueOf(board[i][j].getColor()) == String.valueOf(current_turn))
                {   
                    addMoves(i,j,takes,non_takes,takes_index,non_takes_index);
                }

            }
        }
        if(takes_index>0)
        {
            return takes;
        }
        else
        {
            return non_takes;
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
    private void addMoves(int x, int y, move[] takes, move[] non_takes, int takes_index, int non_takes_index)
    {
        for(int k=0;k<board[x][y].forward_directions.length;k++)
                    {
                        for(int l=-1;l<2;l=l+2)
                        {
                                int r = board[x][y].getRange();
                                for(int m=0;m<r;m++)
                                {
                                    int toY = x + ((board[x][y].forward_directions[k]) * (m + 1));
                                    int toX = y + ((l) * (m + 1));
                                    if(isValidPosition(toX,toY))
                                    {
                                        if(board[toX][toY]==null)
                                        {
                                            non_takes[non_takes_index] = new move(x,y,toX,toY,false);
                                            non_takes_index++;
                                        }
                                        else if(board[toX][toY].getColor()!=board[x][y].getColor())
                                        {
                                            int jumpY = toY + ((board[x][y].forward_directions[k]));
                                            int jumpX = toX + (l);
                                            if(isValidPosition(jumpX,jumpY) && board[jumpX][jumpY]==null && !board[jumpX][jumpY].getToBeTaken())
                                            {
                                                takes[takes_index] = new move(x,y,jumpX,jumpY,true);
                                                takes_index++;
                                            }
                                        }
                                    }
                                    else
                                    {
                                        break;
                                    }
                                
                            }
                        }
                    }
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
        current_turn = is_white_turn ? Color.WHITE : Color.BLACK;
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
