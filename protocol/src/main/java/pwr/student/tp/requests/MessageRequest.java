package pwr.student.tp.requests;

public class MessageRequest extends Request {
    private String message;
    public static final RequestType type = RequestType.message;

    public MessageRequest(String message) {
        this.message = message;
    }

	@Override
	public String toCSV() {
        return type.toString() + CSV_DELIMITER + message;
	}

	public static Request fromCSV(String[] csvArguments) {
        if (csvArguments.length != 2) {
            return null;
        }
        return new MessageRequest(csvArguments[1]);
	}
}

