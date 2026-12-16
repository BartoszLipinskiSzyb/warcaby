package pwr.student.tp;

public class pawn extends pwr.student.tp.piece
{
    public pawn(Color color) {
        this.range = 1;
        this.color = color;
        to_be_taken = false;
        if (color == Color.WHITE) {
            this.text_value = "w";
        } else {
            this.text_value = "b";
        }
    }

}
