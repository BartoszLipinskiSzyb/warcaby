package pwr.student.tp.commands;

import java.util.Map;

import pwr.student.tp.ClientHandler;
import pwr.student.tp.GameInstance;
import pwr.student.tp.responses.PrintMessageResponse;
import pwr.student.tp.responses.Response;
import pwr.student.tp.responses.UpdateBoardResponse;

public class JoinGameCommand implements Command {
    private final Map<String, GameInstance> games;
    private final String code;

    public JoinGameCommand(Map<String, GameInstance> games, String code) {
        this.games = games;
        this.code = code;
    }

    @Override
    public Response execute(ClientHandler caller) {
        GameInstance game = games.get(code);
        if (game == null) {
            return new PrintMessageResponse("Game doesn't exist. Try creating a game", false);
        }
        if (game.getPlayer1() == caller || game.getPlayer2() != null) {
            return new PrintMessageResponse("The game is full. Try joining or creating another game", false);
        }
        caller.joinedGameCode = code;
        game.setPlayer2(caller);
        return new UpdateBoardResponse(game.getSerializedBoard());
    }
}
