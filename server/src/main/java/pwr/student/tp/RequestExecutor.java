package pwr.student.tp;

import pwr.student.tp.requests.CreateGameRequest;
import pwr.student.tp.requests.JoinGameRequest;
import pwr.student.tp.requests.MessageRequest;
import pwr.student.tp.requests.MoveRequest;
import pwr.student.tp.requests.Request;
import pwr.student.tp.responses.Response;

public class RequestExecutor {
    private game game;

    public Response executeRequest(Request req) {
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
        this.game = new game();
        return new Response(200, "game created", false);
    }

    private Response executeJoinRequest(JoinGameRequest req) {
        // start game, assign colors, and allow white player to make a move
        System.out.println("Joinowanie");
        return new Response(200, "<Tu wstaw przykładową planszę>", true);
    }

    private Response executeMoveRequest(MoveRequest req) {
        // this.game.makeMove(req.move)
        return null;
    }
}
