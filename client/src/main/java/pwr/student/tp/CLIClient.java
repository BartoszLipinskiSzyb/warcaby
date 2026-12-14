package pwr.student.tp;

import java.io.Console;
import pwr.student.tp.responses.*;
import pwr.student.tp.requests.*;

public class CLIClient extends Client {
    public static void main(String[] args) {
        // temporary
        String ip = "127.0.0.1";
        int port = Integer.parseInt("54321");
        //

        Client c = new CLIClient();
        if(!c.startConnection(ip, port)) {
            System.out.println("Error while establishing connection with server");
            return;
        }

        Console con = System.console();
        while (true) {
            String response = c.sendMessage(con.readLine().trim());
            System.out.println(response);
        }
    }

	@Override
	protected void processResponse(Response response) {
        System.out.println(response.getText());
	}
}
