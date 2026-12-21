package pwr.student.tp;

// Pattern: Adapter
// Adapter for CLI client purposes like displaying and rotating the board
public class BoardAdapter {
    private piece[][] pieces;
    private boolean white;

    public boolean isWhite() {
        return white;
    }

    public void setIsWhite(boolean white) {
        this.white = white;
    }

    public BoardAdapter() {
        pieces = new piece[8][8];
    }

    public void updateFromCSV(String boardCSV) {
        String[] rows = boardCSV.split("[;\n]");
        if (rows.length != 8) {
            throw new IllegalArgumentException("Expected 8 rows, got " + rows.length);
        }

        for (int i = 0; i < 8; i++) {
            if (rows[i].length() != 8) {
                throw new IllegalArgumentException("Row " + i + " must have 8 fields");
            }
            for (int j = 0; j < 8; j++) {
                pieces[i][j] = toPiece(rows[i].charAt(j));
            }
        }
    }

    private static piece toPiece(char symbol) {
        return switch (symbol) {
            case '.' -> null;
            case 'w' -> new pawn(piece.Color.WHITE);
            case 'b' -> new pawn(piece.Color.BLACK);
            case 'W' -> new queen(piece.Color.WHITE);
            case 'B' -> new queen(piece.Color.BLACK);
            default -> throw new IllegalArgumentException("Unknown symbol: " + symbol);
        };
    }

    public String getPrettyPerspective() {
        StringBuilder header = new StringBuilder("   ");
        StringBuilder body = new StringBuilder();

        for (int j = 0; j < 8; j++) {
            header.append(' ').append(isWhite() ? j : 7 - j);
        }
        header.append('\n');

        for (int i = 0; i < 8; i++) {
            int row = isWhite() ? i : 7 - i;
            body.append(row).append(" |");

            for (int j = 0; j < 8; j++) {
                int col = isWhite() ? j : 7 - j;
                piece p = pieces[row][col];
                body.append(' ').append(p == null ? "." : p.getTextValue());
            }
            body.append(" |\n");
        }

        return header.toString() + body;
    }
}
