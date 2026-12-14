package pwr.student.tp;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import pwr.student.tp.requests.Request;
import pwr.student.tp.responses.Response;

public abstract class Client {
    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader in;


    public boolean startConnection(String ip, int port) {
        try {
            clientSocket = new Socket(ip, port);
            out = new PrintWriter(clientSocket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        } catch (IOException | NumberFormatException e) {
            return false;
        }

        return true;
    }

    public Response sendMessage(Request req) {
        out.println(req.toCSV());
        Response resp = null;
        try {
            resp = Response.fromCSV(in.readLine());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return resp;
    }

    public void stopConnection() throws IOException {
        in.close();
        out.close();
        clientSocket.close();
    }

    protected abstract void processResponse(Response response);
}
