package pwr.student.tp.requests;

public class MoveRequest extends Request {
    private Move move;

    public MoveRequest(int xFrom, int yFrom, int xTo, int yTo) {
        this.type = RequestType.MOVE;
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

    public String toCSV() {
        return "move," + this.move.from.x + "," + this.move.from.y + "," + this.move.to.x + "," + this.move.to.y;
    }

	public static Request fromCSV(String[] csvArguments) {
        if (csvArguments.length != 5) {
            return null;
        }
        try {
            int xFrom = Integer.parseInt(csvArguments[1]);
            int yFrom = Integer.parseInt(csvArguments[2]);
            int xTo = Integer.parseInt(csvArguments[3]);
            int yTo = Integer.parseInt(csvArguments[4]);
            return new MoveRequest(xFrom, yFrom, xTo, yTo);
        } catch (NumberFormatException e) {
            return null;
        }
	}
}   
