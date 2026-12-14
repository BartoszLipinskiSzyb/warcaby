package pwr.student.tp.requests;

public class MoveRequest extends Request {
    private Move move;

    public MoveRequest(Move move) {
        this.move = move;
    }

    // temporary
    private final class Move {
        private Point from;
        private Point to;

        private final class Point {
            public int x;
            public int y;
        }
    }

    @Override
    protected String toCSV() {
        return this.move.from.x + "," + this.move.from.y + "," + this.move.to.x + "," + this.move.to.y + ";";
    }
}
