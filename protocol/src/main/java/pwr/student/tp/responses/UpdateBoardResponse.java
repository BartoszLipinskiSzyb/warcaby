package pwr.student.tp.responses;

public class UpdateBoardResponse extends Response {
	public UpdateBoardResponse(String serializedBoard) {
		super();
        this.broadcast = true;
        this.type = ResponseType.update_board;
        this.text = serializedBoard;
	}
}
