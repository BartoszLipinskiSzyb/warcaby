package pwr.student.tp.responses;

public class UpdateBoardResponse extends Response {
	public UpdateBoardResponse(String serializedBoard) {
		super(serializedBoard, true);
        this.type = ResponseType.update_board;
	}
}
