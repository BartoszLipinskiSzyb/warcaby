package pwr.student.tp.requests;

import pwr.student.tp.responses.Response;

public abstract class Request {
    protected abstract String toCSV();
    public Response send() {
        return new Response(0, "temp");
    }
}
