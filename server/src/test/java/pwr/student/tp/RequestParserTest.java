package pwr.student.tp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import pwr.student.tp.requests.CreateGameRequest;
import pwr.student.tp.requests.JoinGameRequest;
import pwr.student.tp.requests.MessageRequest;
import pwr.student.tp.requests.MoveRequest;

public class RequestParserTest {
    @Test
    public void parseRequests() {
        RequestParser rp = new RequestParser().register(JoinGameRequest.type, csv -> new JoinGameRequest().fromCSV(csv))
            .register(CreateGameRequest.type, csv -> new CreateGameRequest().fromCSV(csv))
            .register(MoveRequest.type, csv -> new MoveRequest().fromCSV(csv))
            .register(MessageRequest.type, csv -> new MessageRequest().fromCSV(csv));

        assertEquals("1234", ((CreateGameRequest) rp.parse(new CreateGameRequest("1234").toCSV())).getGameCode());
        assertEquals("1234", ((JoinGameRequest) rp.parse(new JoinGameRequest("1234").toCSV())).getGameCode());
        assertEquals(1, ((MoveRequest)rp.parse(new MoveRequest(1,2,3,4).toCSV())).getMove().getFrom().getX());
        assertEquals(4, ((MoveRequest)rp.parse(new MoveRequest(1,2,3,4).toCSV())).getMove().getTo().getY());
    }
}
