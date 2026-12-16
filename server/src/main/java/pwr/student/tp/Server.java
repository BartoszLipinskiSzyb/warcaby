package pwr.student.tp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

import pwr.student.tp.requests.CreateGameRequest;
import pwr.student.tp.requests.JoinGameRequest;
import pwr.student.tp.requests.MessageRequest;
import pwr.student.tp.requests.MoveRequest;
import pwr.student.tp.requests.Request;
import pwr.student.tp.responses.Response;

public class Server {
    private ServerSocket serverSocket;
    private RequestParser rp;
    private RequestExecutor re;
    public List<ClientHandler> clients;

    public static void main(String[] args) {
        Server s = new Server();
        s.clients = new ArrayList<>();
        s.rp = new RequestParser().register(JoinGameRequest.type, JoinGameRequest::fromCSV)
                                  .register(CreateGameRequest.type, CreateGameRequest::fromCSV)
                                  .register(MoveRequest.type, MoveRequest::fromCSV)
                                  .register(MessageRequest.type, MessageRequest::fromCSV);
        s.re = new RequestExecutor();
        s.start(54321);
    }

    public void start(int port) {
        try {
            serverSocket = new ServerSocket(port);
        } catch (IOException e) {
            System.out.println("Error while starting socket: " + e.getMessage());
        }

        while (true) {
            try {
                ClientHandler client = new ClientHandler(serverSocket.accept(), this);
                clients.add(client);
                client.start();
            } catch (IOException e) {
                System.out.println("Error while accepting client connection: " + e.getMessage());
            }
        }
    }

    public void stop() {
        try {
            serverSocket.close();
        } catch (IOException e) {
            System.out.println("Error while closing server socket: " + e.getMessage());
        }
    }

    private static class ClientHandler extends Thread {
        private Socket clientSocket;
        private BufferedReader in;
        private PrintWriter out;
        private Server s;

        public ClientHandler(Socket socket, Server s) {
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

                System.out.println(inputLine);
                Request clientRequest = s.rp.parse(inputLine);

                Response res = s.re.executeRequest(clientRequest);

                if (res.isBroadcast()) {
                    System.out.println(s.clients.size());
                    for (ClientHandler client : s.clients) {
                        client.out.println(res.toCSV());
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
}
