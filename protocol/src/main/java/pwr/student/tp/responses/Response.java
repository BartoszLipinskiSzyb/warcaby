package pwr.student.tp.responses;

public class Response {
    private int statusCode;
    private String text;
    private boolean broadcast;

    public Response(int code, String respMsg, boolean broadcast) {
        this.statusCode = code;
        this.text = respMsg;
        this.broadcast = broadcast;
    }
    private Response() {
    }

    public String getText() {
        return this.text;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public boolean isBroadcast() {
        return this.broadcast;
    }

    public static Response fromCSV(String text) {
        Response r = new Response();

        String[] splitted = text.split(",");
        r.statusCode = Integer.parseInt(splitted[0]);
        r.text = text;

        return r;
    }

    public String toCSV() {
        return this.statusCode + "," + this.text;
    }
}
