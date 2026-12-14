package pwr.student.tp.requests;

public class MoveRequest implements Request {
    private Move move;

    public MoveRequest(int xFrom, int yFrom, int xTo, int yTo) {
        this.move = new Move(new Point(xFrom, yFrom), new Point(xTo, yTo));
    }

    // temporary
    private final class Move {
        private Point from;
        private Point to;

        public Move(Point from, Point to) {
            this.from = from;
            this.to = to;
        }

    }
    private final class Point {
        private int x;
        private int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    @Override
    public String toCSV() {
        return "move," + this.move.from.x + "," + this.move.from.y + "," + this.move.to.x + "," + this.move.to.y + ";";
    }
}   
