package pwr.student.tp;

public class queen extends pwr.student.tp.piece
{
    public queen(Color color) {
        this.color = color;
        this.range = 7;
        this.to_be_taken = false;
        if (color == Color.WHITE) {
            this.text_value = "W";
        } else {
            this.text_value = "B";
        }
        this.forward_directions = new int[]{1, -1};
    }

    
}
