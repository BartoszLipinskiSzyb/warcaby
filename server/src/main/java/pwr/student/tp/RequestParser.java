package pwr.student.tp;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import pwr.student.tp.requests.Request;

public class RequestParser {
    private final Map<String, Function<String[], Request>> requestFactoryMethods = new HashMap<>();

    public RequestParser register(String command, Function<String[], Request> requestFactoryMethod) {
        requestFactoryMethods.put(command, requestFactoryMethod);
        return this;
    }

    public Request parse(String csv) {
        String[] splitted = csv.split(",");
        Function<String[], Request> f = requestFactoryMethods.get(splitted[0]);
        return f != null ? f.apply(splitted) : null;
    }
}
