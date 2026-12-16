package pwr.student.tp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

import pwr.student.tp.requests.JoinGameRequest;
import pwr.student.tp.requests.Request;

public class SerializationTest {
    @Test
    public void joinGameSerializationTest() {
        JoinGameRequest req = new JoinGameRequest("gameCode");
        String serialized = req.toCSV();
        JoinGameRequest reqRecreated = new JoinGameRequest().fromCSV(serialized.split(Request.CSV_DELIMITER));
        assertEquals(serialized, reqRecreated.toCSV());
    }

    @Test
    public void joinGameInvalidCodeShouldYieldNull() {
        JoinGameRequest req = new JoinGameRequest("invalid,code");
        JoinGameRequest recreated = new JoinGameRequest().fromCSV(req.toCSV().split(Request.CSV_DELIMITER));
        assertNull(recreated);
    }
}
