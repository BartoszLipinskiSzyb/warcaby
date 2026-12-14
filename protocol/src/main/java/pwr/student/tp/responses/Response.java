package pwr.student.tp.responses;

public class Response {
    private int statusCode;
    private String text;

    public Response(int code, String respMsg) {
        this.statusCode = code;
        this.text = respMsg;
    }
    private Response() {
    }

    public String getText() {
        return this.text;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    // TODO: zastanowić się jak ujednolicić formę zapytań i odpowiedzi
    public static Response fromCSV(String text) {
        Response r = new Response();

        String[] splitted = text.split(",");
        r.statusCode = Integer.parseInt(splitted[0]);
        r.text = text.split(",")[1];

        return r;
    }

    public String toCSV() {
        return this.statusCode + "," + this.text;
    }
}
