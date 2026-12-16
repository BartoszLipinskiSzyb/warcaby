package pwr.student.tp.requests;

import pwr.student.tp.CSVSerializable;
import pwr.student.tp.responses.Response;

public abstract class Request extends CSVSerializable {
    public enum RequestType {
        create,
        join,
        move,
        message
    }

    public RequestType type;
    public abstract String toCSV();
}
