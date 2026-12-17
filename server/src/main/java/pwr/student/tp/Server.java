package pwr.student.tp;

import java.io.IOException;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.List;

import pwr.student.tp.requests.CreateGameRequest;
import pwr.student.tp.requests.JoinGameRequest;
import pwr.student.tp.requests.MessageRequest;
import pwr.student.tp.requests.MoveRequest;

public class Server {
    private ServerSocket serverSocket;
    public RequestParser rp;
    public RequestExecutor re;
    public List<ClientHandler> clients;

    public static void main(String[] args) {
        Server s = new Server();
        s.clients = new ArrayList<>();
        s.rp = new RequestParser().register(JoinGameRequest.type, csv -> new JoinGameRequest().fromCSV(csv))
                                  .register(CreateGameRequest.type, csv -> new CreateGameRequest().fromCSV(csv))
                                  .register(MoveRequest.type, csv -> new MoveRequest().fromCSV(csv))
                                  .register(MessageRequest.type, csv -> new MessageRequest().fromCSV(csv));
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
}
