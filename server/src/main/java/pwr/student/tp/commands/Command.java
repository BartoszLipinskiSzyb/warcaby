package pwr.student.tp.commands;

import pwr.student.tp.ClientHandler;
import pwr.student.tp.responses.Response;

// Pattern: Command
public interface Command {
    Response execute(ClientHandler caller);
}
