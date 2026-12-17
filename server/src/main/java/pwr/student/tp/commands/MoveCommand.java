package pwr.student.tp.commands;

import java.util.Map;

import pwr.student.tp.ClientHandler;
import pwr.student.tp.GameInstance;
import pwr.student.tp.requests.MoveRequest.Move;
import pwr.student.tp.responses.PrintMessageResponse;
import pwr.student.tp.responses.Response;
import pwr.student.tp.responses.UpdateBoardResponse;

public class MoveCommand implements Command {
    private final Map<String, GameInstance> games;
    private Move move;

    public MoveCommand(Map<String, GameInstance> games, Move m) {
        this.games = games;
        this.move = m;
    }

    @Override
    public Response execute(ClientHandler caller) {
        if (caller.joinedGameCode == null) {
            return new PrintMessageResponse("Join or create a game to make a move", false);
        }
        GameInstance game = games.get(caller.joinedGameCode);
        if (game == null) {
            return new PrintMessageResponse("Game " + caller.joinedGameCode + " doesn't exist anymore", false);
        }

        game.makeMove(move, caller);

        return new UpdateBoardResponse(game.getSerializedBoard());
    }
}
