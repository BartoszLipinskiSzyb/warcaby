package pwr.student.tp;

public class move {

    private int fromX;
    private int fromY;
    private int toX;
    private int toY;
    private boolean isTake;

    public move(int fromX, int fromY, int toX, int toY, boolean isTake) {
        this.fromX = fromX;
        this.fromY = fromY;
        this.toX = toX;
        this.toY = toY;
        this.isTake = isTake;
    }

    public int getFromY() {
        return fromY;
    }
    public int getFromX() {
        return fromX;
    }
    public int getToX() {
        return toX;
    }
    public int getToY() {
        return toY;
    }
}