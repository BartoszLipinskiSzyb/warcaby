package pwr.student.tp.requests;

public class JoinGameRequest implements Request {
    private String gameCode;

    public JoinGameRequest(String gameCode) {
        this.gameCode = gameCode;
    }

	@Override
	public String toCSV() {
        return "join," + gameCode + ";";
	}
}
