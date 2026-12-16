package pwr.student.tp.requests;

public class CreateGameRequest extends Request {
    private String gameCode;
    public static final RequestType type = RequestType.create;

    public CreateGameRequest(String gameCode) {
        this.gameCode = gameCode;
    }

    public CreateGameRequest() {}

	@Override
	public String toCSV() {
        return type.toString() + CSV_DELIMITER + gameCode;
	}

	public CreateGameRequest fromCSV(String[] csvArguments) {
        if (csvArguments.length != 2) {
            return null;
        }

        this.gameCode = csvArguments[1];
        return this;
	}

    public String getGameCode() {
        return gameCode;
    }
}
