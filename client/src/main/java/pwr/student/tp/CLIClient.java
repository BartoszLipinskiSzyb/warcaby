package pwr.student.tp;

import java.io.Console;
import java.io.IOException;

import pwr.student.tp.responses.*;
import pwr.student.tp.requests.*;

public class CLIClient extends Client {
    private static final String CONSOLE_PROMPT_SYMBOL = "> ";
    private static final String IFS = " ";

    public static void main(String[] args) {
        String ip = args[0];
        int port = Integer.parseInt(args[1]);

        CLIClient c = new CLIClient();
        if(!c.startConnection(ip, port)) {
            System.out.println("Error while establishing connection with server");
            return;
        }
        Console con = System.console();
        while (true) {
            System.out.print(CONSOLE_PROMPT_SYMBOL);
            String userInput = con.readLine().trim();
            Request req = c.processUserInput(userInput);
            if (req != null) {
                Response res = c.sendMessage(req);
                if (res != null) {
                    c.processResponse(res);
                }
            }
        }
    }

    private Request processUserInput(String userInput) {
        userInput = userInput.replaceAll("\\s+", " ");
        String[] splitted = userInput.split(IFS);

        Request req = null;
        // TODO: use request factory
        switch (splitted[0]) {
            case "create":
            case "c":
                if (splitted.length != 2) {
                    System.out.println("Usage: create gameCode");
                    break;
                }
                req = new CreateGameRequest(splitted[1]);
                break;
            case "join":
            case "j":
                if (splitted.length != 2) {
                    System.out.println("Usage: join gameCode");
                    break;
                }
                req = new JoinGameRequest(splitted[1]);
                break;
            case "help":
            case "h":
                System.out.println("create/c gameCode - start game that can be joined by " + CONSOLE_PROMPT_SYMBOL + "join/j gameCode\njoin gameCode - use code to join\nmove/m xFrom yFrom xTo yTo - move pawn on the board\nhelp/h - display this message\nexit/x/bye - disconnect and exit application");
                break;
            case "move":
            case "m":
                if (splitted.length != 5) {
                    System.out.println("Usage: move xFrom yFrom xTo yTo");
                    break;
                }
                try {
                    int xFrom = Integer.parseInt(splitted[1]);
                    int yFrom = Integer.parseInt(splitted[2]);
                    int xTo = Integer.parseInt(splitted[3]);
                    int yTo = Integer.parseInt(splitted[4]);
                    req = new MoveRequest(xFrom, yFrom, xTo, yTo);
                } catch (NumberFormatException e) {
                    System.out.println("Usage: move xFrom yFrom xTo yTo");
                    break;
                }
                break;
            case "exit":
            case "x":
            case "bye":
                System.out.println("Bye!");
                try {
                    stopConnection();
                } catch (IOException e) {
                    System.out.println("Error while closing socket");
                    System.exit(1);
                }
                System.exit(0);
                break;
            default:
                System.out.println("Incorrect command. See " + CONSOLE_PROMPT_SYMBOL + "help");
        }

        return req;
    }

	@Override
	protected void processResponse(Response res) {
        System.out.println(res.getText());
	}
}
