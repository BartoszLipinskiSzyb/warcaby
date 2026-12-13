package pwr.student.tp;

public class game {

    private board board;
    private boolean is_white_turn;
    private boolean is_game_over;
    public game() {
        board = new board();
        is_white_turn = true;
        is_game_over = false;
    }
    public void check_game_over() {
        if (board.getBlackPieces() == 0 || board.getWhitePieces() == 0) {
            is_game_over = true;
        }
    }
    
}
