package pwr.student.tp.requests;

public class JoinGameRequest extends Request {
    private String gameCode;
    public static final RequestType type = RequestType.join;

    public JoinGameRequest(String gameCode) {
        this.gameCode = gameCode;
    }

	public String toCSV() {
        return type.toString() + CSV_DELIMITER + gameCode;
	}

    public static JoinGameRequest fromCSV(String[] csvArguments) {
        if (csvArguments.length != 2) {
            return null;
        }

		return new JoinGameRequest(csvArguments[1]);
	}

    public String getGameCode() {
        return this.gameCode;
    }
}
