package pwr.student.tp.responses;

public class PrintMessageResponse extends Response {
	public PrintMessageResponse(String respMsg, boolean broadcast) {
		super(respMsg, broadcast);
        this.type = ResponseType.print_message;
	}
}
