package pwr.student.tp;

public class piece {
    enum Color {
        WHITE, BLACK
    }
    Color color;
    boolean to_be_taken;
    String text_value;
    int range;
    int[] forward_directions;
    public String getTextValue() {
        return text_value;
    }
    public Color getColor() {
        return color;
    }
    public int getRange() {
        return range;
    }
    public boolean getToBeTaken() {
        return to_be_taken;
    }
}
