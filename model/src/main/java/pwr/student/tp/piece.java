package pwr.student.tp;

public class piece {
    enum Color {
        WHITE, BLACK
    }
    Color color;
    String text_value;
    public String getTextValue() {
        return text_value;
    }
    public Color getColor() {
        return color;
    }
}
