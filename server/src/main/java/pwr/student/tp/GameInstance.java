package pwr.student.tp;

import pwr.student.tp.requests.MoveRequest.Move;

public class GameInstance {
    private game g;
    private ClientHandler player1;
    private ClientHandler player2;

    public GameInstance() {
        this.g = new game();
    }

    public GameInstance(ClientHandler p1, ClientHandler p2) {
        this.g = new game();
        this.player1 = p1;
        this.player2 = p2;
    }

    public void setPlayer1(ClientHandler player) {
        this.player1 = player;
    }

    public void setPlayer2(ClientHandler player) {
        this.player2 = player;
    }

    public ClientHandler getPlayer1() {
        return this.player1;
    }

    public ClientHandler getPlayer2() {
        return this.player2;
    }

    public void makeMove(Move m, ClientHandler player) {
        // X and Y swapped to compensate for swapped X and Y meaning in server and model
        System.out.println(player);
        g.make_move(m.getFrom().getY(), m.getFrom().getX(), m.getTo().getY(), m.getTo().getX(), player1.equals(player));
    }

    public String getSerializedBoard() {
        return g.get_board_state().replaceAll("\n", ";");
    }
}
