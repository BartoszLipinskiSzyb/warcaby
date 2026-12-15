package pwr.student.tp.requests;

public class MessageRequest extends Request {
    private String message;

    public MessageRequest(String message) {
        this.type = RequestType.MESSAGE;
        this.message = message;
    }

	@Override
	public String toCSV() {
        return "message," + message;
	}

	public static Request fromCSV(String[] csvArguments) {
        if (csvArguments.length != 2) {
            return null;
        }
        return new MessageRequest(csvArguments[1]);
	}
}

