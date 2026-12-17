package pwr.student.tp.requests;

import pwr.student.tp.CSVSerializable;

public abstract class Request extends CSVSerializable {
    public enum RequestType {
        create,
        join,
        move,
        message
    }

    public RequestType type;
    public abstract String toCSV();
    public abstract Request fromCSV(String[] csvArgs);
}
