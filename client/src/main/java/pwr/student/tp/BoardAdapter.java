package pwr.student.tp;

// Adapter for CLI client purposes like displaying and rotating the board
public class BoardAdapter {
    private board b;

    public BoardAdapter(board b) {
        this.b = b;
    }

    public BoardAdapter(String boardCSV) {
        
    }
}
