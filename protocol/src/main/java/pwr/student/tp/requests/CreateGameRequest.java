package pwr.student.tp.requests;

public class CreateGameRequest implements Request {
    private String gameCode;

    public CreateGameRequest(String gameCode) {
        this.gameCode = gameCode;
    }

	@Override
	public String toCSV() {
        return "create," + gameCode + ";";
	}
}
