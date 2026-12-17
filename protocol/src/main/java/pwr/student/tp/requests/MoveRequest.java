package pwr.student.tp.requests;

public class MoveRequest extends Request {
    private Move move;
    public static final RequestType type = RequestType.move;

    public MoveRequest(int xFrom, int yFrom, int xTo, int yTo) {
        this.move = new Move(new Point(xFrom, yFrom), new Point(xTo, yTo));
    }

    public MoveRequest() {}

    public final class Move {
        private Point from;
        private Point to;

        public Move(Point from, Point to) {
            this.from = from;
            this.to = to;
        }

        public Point getFrom() {
            return this.from;
        }

        public Point getTo() {
            return this.to;
        }
    }
    public final class Point {
        private int x;
        private int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }
    }

    @Override
    public String toCSV() {
        return type.toString() + CSV_DELIMITER +
               this.move.from.x + CSV_DELIMITER +
               this.move.from.y + CSV_DELIMITER +
               this.move.to.x + CSV_DELIMITER +
               this.move.to.y;
    }

	public MoveRequest fromCSV(String[] csvArguments) {
        if (csvArguments.length != 5) {
            return null;
        }
        try {
            int xFrom = Integer.parseInt(csvArguments[1]);
            int yFrom = Integer.parseInt(csvArguments[2]);
            int xTo = Integer.parseInt(csvArguments[3]);
            int yTo = Integer.parseInt(csvArguments[4]);
            this.move = new Move(new Point(xFrom, yFrom), new Point(xTo, yTo));
            return this;
        } catch (NumberFormatException e) {
            return null;
        }
	}

    public Move getMove() {
        return this.move;
    }
}   
