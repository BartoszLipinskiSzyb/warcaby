package pwr.student.tp.responses;

import pwr.student.tp.CSVSerializable;

public class Response extends CSVSerializable {
    public enum ResponseType {
        update_board,
        print_message,
        set_color,
        end_game
    };

    protected ResponseType type;
    protected String text;
    protected boolean broadcast;

    public Response(String respMsg, boolean broadcast) {
        this.text = respMsg;
        this.broadcast = broadcast;
    }
    protected Response() {
    }

    public String getText() {
        return this.text;
    }

    public ResponseType getType() {
        return this.type;
    }

    public boolean isBroadcast() {
        return this.broadcast;
    }

    public static Response fromCSV(String text) {
        Response r = new Response();

        String[] splitted = text.split(CSV_DELIMITER, 2);
        r.type = ResponseType.valueOf(splitted[0]);
        r.text = splitted[1];

        return r;
    }

    public String toCSV() {
        return type.toString() + CSV_DELIMITER + this.text;
    }
}
