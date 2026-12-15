package pwr.student.tp.requests;

public abstract class Request {
    public enum RequestType {
        CREATE,
        JOIN,
        MOVE,
        MESSAGE
    }

    RequestType type;
    public abstract String toCSV();
}
