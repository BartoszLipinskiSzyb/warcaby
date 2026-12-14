package pwr.student.tp.requests;

public class MessageRequest implements Request {
    private String message;

    public MessageRequest(String message) {
        this.message = message;
    }

	@Override
	public String toCSV() {
        return "message," + message + ";";
	}
}

