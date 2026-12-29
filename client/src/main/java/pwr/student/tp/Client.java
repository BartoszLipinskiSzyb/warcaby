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

    private boolean connected = false;

    public boolean startConnection(String ip, String port) {
        int portInt;
        try {
            portInt = Integer.parseInt(port);
        } catch (NumberFormatException e) {
            return false;
        }
        return startConnection(ip, portInt);
    }

    public boolean startConnection(String ip, int port) {
        try {
            clientSocket = new Socket(ip, port);
            out = new PrintWriter(clientSocket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        } catch (IOException | NumberFormatException e) {
            this.connected = false;
            return false;
        }

        new Thread(() -> {
            try {
                awaitFromServer();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }).start();


        this.connected = true;
        return true;
    }

    public void awaitFromServer() throws Exception {
        while (true) {
            Response res = Response.fromCSV(in.readLine());
            processResponse(res);
        }
    }


    public void sendMessage(Request req) {
        out.println(req.toCSV());
    }

    public void stopConnection() throws IOException {
        this.connected = false;
        in.close();
        out.close();
        clientSocket.close();
    }

    protected abstract void processResponse(Response response);

    public boolean isConnected() {
        return this.connected;
    }
}
