package pwr.student.tp.requests;

public class JoinGameRequest extends Request {
    private String gameCode;

    public JoinGameRequest(String gameCode) {
        this.type = RequestType.JOIN;
        this.gameCode = gameCode;
    }

	public String toCSV() {
        return "join," + gameCode;
	}

    public static Request fromCSV(String[] csvArguments) {
        if (csvArguments.length != 2) {
            return null;
        }

		return new JoinGameRequest(csvArguments[1]);
	}
}
