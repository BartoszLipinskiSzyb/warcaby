package pwr.student.tp;

import java.io.Console;
import java.io.IOException;

import pwr.student.tp.responses.*;
import pwr.student.tp.responses.Response.ResponseType;
import pwr.student.tp.requests.*;

public class CLIClient extends Client {
    private static final String CONSOLE_PROMPT_SYMBOL = "";
    private static final String IFS = " ";

    BoardAdapter boardAdapter = new BoardAdapter();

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
                c.sendMessage(req);
            }
        }
    }

    private Request processUserInput(String userInput) {
        userInput = userInput.replaceAll("\\s+", " ");
        String[] splitted = userInput.split(IFS);

        Request req = null;
        switch (splitted[0]) {
            case "help":
            case "h":
                System.out.println("create/c gameCode - start game that can be joined by " + CONSOLE_PROMPT_SYMBOL + "join/j gameCode\njoin gameCode - use code to join\nmove/m xFrom yFrom xTo yTo - move pawn on the board\nhelp/h - display this message\nexit/x/bye - disconnect and exit application");
                break;

            case "create":
            case "c":
                req = new CreateGameRequest().fromCSV(splitted);
                if (req == null) {
                    System.out.println("Usage: create gameCode");
                }
                break;

            case "join":
            case "j":
                req = new JoinGameRequest().fromCSV(splitted);
                if (req == null) {
                    System.out.println("Usage: join gameCode");
                }
                break;

            case "move":
            case "m":
                req = new MoveRequest().fromCSV(splitted);
                if (req == null) {
                    System.out.println("Usage: move xFrom yFrom xTo yTo");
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
        ResponseType type = res.getType();
        if (type != null) {
            switch (type) {
                case update_board:
                    boardAdapter.updateFromCSV(res.getText());
                    System.out.println(boardAdapter.getPrettyPerspective());
                    return;

                case set_color:
                    boardAdapter.setIsWhite("white".equals(res.getText()));
                    return;

                case print_message:
                    System.out.println(res.getText());
                    return;

                default:
                    break;
            }
        }

        System.out.println("Error: invalid server response header");
	}
}
