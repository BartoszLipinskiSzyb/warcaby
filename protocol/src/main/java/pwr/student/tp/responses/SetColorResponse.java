package pwr.student.tp.responses;

public class SetColorResponse extends Response {
	public SetColorResponse(boolean isWhite) {
		super(isWhite ? "white" : "black", false);
        this.type = ResponseType.set_color;
	}
}
