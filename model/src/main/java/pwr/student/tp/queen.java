package pwr.student.tp;

public class queen extends pwr.student.tp.piece
{
    public queen(Color color) {
        this.color = color;
        if (color == Color.WHITE) {
            this.text_value = "W";
        } else {
            this.text_value = "B";
        }
    }

    
}
