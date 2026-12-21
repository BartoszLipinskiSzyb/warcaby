package pwr.student.tp;

public class pawn extends pwr.student.tp.piece
{
    public pawn(Color color) {
        this.range = 1;
        this.color = color;
        this.to_be_taken = false;
        if (color == Color.WHITE) {
            this.text_value = "w";
            this.forward_directions = new int[]{1};
        } else {
            this.text_value = "b";
            this.forward_directions = new int[]{-1};
        }
    }

}
