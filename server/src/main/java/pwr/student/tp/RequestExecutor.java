package pwr.student.tp;

import java.util.HashMap;
import java.util.Map;

import pwr.student.tp.requests.CreateGameRequest;
import pwr.student.tp.requests.JoinGameRequest;
import pwr.student.tp.requests.MessageRequest;
import pwr.student.tp.requests.MoveRequest;
import pwr.student.tp.requests.Request;
import pwr.student.tp.responses.PrintMessageResponse;
import pwr.student.tp.responses.Response;
import pwr.student.tp.responses.UpdateBoardResponse;

public class RequestExecutor {
    private Map<String, GameInstance> games = new HashMap<>();

    private ClientHandler lastCaller;

    public Response executeRequest(Request req, ClientHandler caller) {
        lastCaller = caller;
        if (req instanceof CreateGameRequest) {
            return executeCreateRequest((CreateGameRequest) req);
        } else if (req instanceof JoinGameRequest) {
            return executeJoinRequest((JoinGameRequest) req);
        } else if (req instanceof MoveRequest) {
            return executeMoveRequest((MoveRequest) req);
        } else if (req instanceof MessageRequest) {
            return null;
        } else {
            return null;
        }
    }

    private Response executeCreateRequest(CreateGameRequest req) {
        if (games.containsKey(req.getGameCode())) {
            return new PrintMessageResponse("Game exists. Try joining the game", false);
        }

        GameInstance newGame = new GameInstance();
        newGame.setPlayer1(lastCaller);
        games.put(req.getGameCode(), newGame);

        lastCaller.joinedGameCode = req.getGameCode();

        return new PrintMessageResponse("Game " + req.getGameCode() + " created", false);
    }

    private Response executeJoinRequest(JoinGameRequest req) {
        if (!games.containsKey(req.getGameCode())) {
            return new PrintMessageResponse("Game doesn't exist. Try creating a game", false);
        }
        GameInstance joinedGame = games.get(req.getGameCode());
        if (joinedGame.getPlayer2() == null || joinedGame.getPlayer1() != lastCaller) {
            joinedGame.setPlayer2(lastCaller);
            lastCaller.joinedGameCode = req.getGameCode();
            return new UpdateBoardResponse(joinedGame.getSerializedBoard());
        } else {
            return new PrintMessageResponse("The game is full. Try joining or creating another game", false);
        }
    }

    private Response executeMoveRequest(MoveRequest req) {
        if (lastCaller.joinedGameCode == null) {
            return new PrintMessageResponse("Join or create a game to make a move", false);
        }

        GameInstance game = games.get(lastCaller.joinedGameCode);

        if (game == null) {
            return new PrintMessageResponse("Game " + lastCaller.joinedGameCode + " doesn't exist anymore", false);
        }

        // TODO: sprawdzenie czy jest ruch użytkownika requestującego ruch i wykonanie go lub nie
        //
        //

        return new UpdateBoardResponse(game.getSerializedBoard());
    }
}
