package pwr.student.tp;
import java.io.BufferedReader;
import java.io.Console;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader in;

    public static void main(String[] args) {
        // temporary
        String ip = "127.0.0.1";
        int port = Integer.parseInt("54321");
        //

        Client c = new Client();
        try {
            c.startConnection(ip, port);
        } catch (IOException e) {
            System.out.println("Error while establishing connection with " + ip + ":" + port);
            return;
        } catch (NumberFormatException e) {
            System.out.println("Provide correct port number");
            return;
        }

        Console con = System.console();
        while (true) {
            String response = c.sendMessage(con.readLine().trim());
            System.out.println(response);
        }
    }

    public void startConnection(String ip, int port) throws IOException {
        clientSocket = new Socket(ip, port);
        out = new PrintWriter(clientSocket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
    }

    public String sendMessage(String msg) {
        out.println(msg);
        String resp = null;
        try {
            resp = in.readLine();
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
}
