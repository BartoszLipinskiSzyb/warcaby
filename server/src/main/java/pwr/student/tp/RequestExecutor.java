package pwr.student.tp;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import pwr.student.tp.commands.Command;
import pwr.student.tp.commands.CreateGameCommand;
import pwr.student.tp.commands.JoinGameCommand;
import pwr.student.tp.commands.MoveCommand;
import pwr.student.tp.requests.CreateGameRequest;
import pwr.student.tp.requests.JoinGameRequest;
import pwr.student.tp.requests.MoveRequest;
import pwr.student.tp.requests.Request;
import pwr.student.tp.responses.PrintMessageResponse;
import pwr.student.tp.responses.Response;

public class RequestExecutor {
    private final Map<String, GameInstance> games = new HashMap<>();
    private final Map<Class<? extends Request>, Function<Request, Command>> commands = new HashMap<>();

    public RequestExecutor() {
        commands.put(CreateGameRequest.class,
                r -> new CreateGameCommand(games, ((CreateGameRequest) r).getGameCode()));
        commands.put(JoinGameRequest.class,
                r -> new JoinGameCommand(games, ((JoinGameRequest) r).getGameCode()));
        commands.put(MoveRequest.class,
                r -> new MoveCommand(games, ((MoveRequest) r).getMove()));
    }

    public synchronized Response executeRequest(Request req, ClientHandler caller) {
        Function<Request, Command> factory = req == null ? null : commands.get(req.getClass());
        if (factory == null) {
            return new PrintMessageResponse("Unsupported request", false);
        }
        return factory.apply(req).execute(caller);
    }

    public GameInstance getGame(String gameCode) {
        return games.get(gameCode);
    }
}
