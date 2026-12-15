package pwr.student.tp.requests;

public class CreateGameRequest extends Request {
    private String gameCode;

    public CreateGameRequest(String gameCode) {
        this.type = RequestType.CREATE;
        this.gameCode = gameCode;
    }

	@Override
	public String toCSV() {
        return "create," + gameCode;
	}

	public static Request fromCSV(String[] csvArguments) {
        if (csvArguments.length != 2) {
            return null;
        }

		return new CreateGameRequest(csvArguments[1]);
	}
}
