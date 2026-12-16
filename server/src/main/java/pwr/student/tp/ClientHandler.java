package pwr.student.tp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import pwr.student.tp.requests.Request;
import pwr.student.tp.responses.Response;

public class ClientHandler extends Thread {
    private Socket clientSocket;
    private BufferedReader in;
    private PrintWriter out;
    private Server s;

    public String joinedGameCode;

    public ClientHandler(Socket socket, Server s) {
        this.joinedGameCode = null;
        this.clientSocket = socket;
        this.s = s;
    }

    public void run() {
        System.out.println("Joining client number " + s.clients.size());
        if(!setupStreams()) {
            return;
        }

        clientLoop();   

        closeConnection();
    }

    private boolean setupStreams() {
        try {
            out = new PrintWriter(clientSocket.getOutputStream(), true);
        } catch (IOException e) {
            System.out.println("Error while getting output stream to client: " + e.getMessage());
            return false;
        }
        try {
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        } catch (IOException e) {
            System.out.println("Error while getting input stream from client: " + e.getMessage());
            return false;
        }
        return true;
    }

    private void clientLoop() {
        String inputLine = "";
        while (true) {
            try {
                inputLine = in.readLine();
            } catch (IOException e) {
                System.out.println("Error while reading line from client");
                continue;
            }

            if (inputLine == null) {
                break;
            }

            Request clientRequest = s.rp.parse(inputLine);
            Response res = s.re.executeRequest(clientRequest, this);

            if (res.isBroadcast()) {
                // TODO: replace with observer pattern
                for (ClientHandler client : s.clients) {
                    if ((client.joinedGameCode).equals(this.joinedGameCode)) {
                        client.out.println(res.toCSV());
                    }
                }
            } else {
                out.println(res.toCSV());
            }
        }
    }

    private void closeConnection() {
        s.clients.remove(this);
        try {
            in.close();
            out.close();
            clientSocket.close();
        } catch (IOException e) {
            System.out.println("Error while closing client socket: " + e.getMessage());
        }
    }
}
