package pwr.student.tp.requests;

public class CreateGameRequest extends Request {
    private String gameCode;
    public static final RequestType type = RequestType.create;

    public CreateGameRequest(String gameCode) {
        this.gameCode = gameCode;
    }

	@Override
	public String toCSV() {
        return type.toString() + CSV_DELIMITER + gameCode;
	}

	public static Request fromCSV(String[] csvArguments) {
        if (csvArguments.length != 2) {
            return null;
        }

		return new CreateGameRequest(csvArguments[1]);
	}

    public String getGameCode() {
        return gameCode;
    }
}
