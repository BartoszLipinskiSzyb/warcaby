package pwr.student.tp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import pwr.student.tp.requests.Request;
import pwr.student.tp.responses.Response;
import pwr.student.tp.responses.SetColorResponse;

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
                closeConnection();
                return;
            }

            if (inputLine == null) {
                break;
            }

            Request clientRequest = s.rp.parse(inputLine);
            Response res = s.re.executeRequest(clientRequest, this);

            if (res.isBroadcast()) {
                GameInstance currentGame = s.re.getGame(joinedGameCode);
                // TODO: random white black color
                currentGame.getPlayer1().out.println(new SetColorResponse(true).toCSV());
                currentGame.getPlayer2().out.println(new SetColorResponse(false).toCSV());

                currentGame.getPlayer1().out.println(res.toCSV());
                currentGame.getPlayer2().out.println(res.toCSV());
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
