package pwr.student.tp;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import pwr.student.tp.requests.Request;
import pwr.student.tp.requests.Request.RequestType;

public class RequestParser {
    // Pattern: factory methods
    private final Map<String, Function<String[], Request>> requestFactoryMethods = new HashMap<>();

    public RequestParser register(RequestType type, Function<String[], Request> requestFactoryMethod) {
        requestFactoryMethods.put(type.toString().toLowerCase(), requestFactoryMethod);
        return this;
    }

    public Request parse(String csv) {
        String[] splitted = csv.split(Request.CSV_DELIMITER);
        Function<String[], Request> f = requestFactoryMethods.get(splitted[0]);
        return f != null ? f.apply(splitted) : null;
    }
}
