package pwr.student.tp.commands;

import java.util.Map;

import pwr.student.tp.ClientHandler;
import pwr.student.tp.GameInstance;
import pwr.student.tp.responses.*;

public class CreateGameCommand implements Command {
    private final Map<String, GameInstance> games;
    private final String code;

    public CreateGameCommand(Map<String, GameInstance> games, String code) {
        this.games = games;
        this.code = code;
    }

    @Override
    public Response execute(ClientHandler caller) {
        GameInstance game = new GameInstance();
        game.setPlayer1(caller);
        if (games.putIfAbsent(code, game) != null) {
            return new PrintMessageResponse("Game exists. Try joining the game", false);
        }
        caller.joinedGameCode = code;
        return new PrintMessageResponse("Game " + code + " created", false);
    }
}
