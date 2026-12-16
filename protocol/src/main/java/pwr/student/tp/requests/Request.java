package pwr.student.tp.requests;

public abstract class Request {
    public enum RequestType {
        create,
        join,
        move,
        message
    }

    public RequestType type;
    public abstract String toCSV();
}
