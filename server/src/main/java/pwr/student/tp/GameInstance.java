package pwr.student.tp;

//TODO: zamiast mnóstwa kontruktorów is setterów użyć wzorca builder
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

    public String getSerializedBoard() {
        // TODO: return game.board.toString()
        // MOCK: starting board
        return ".w.w.w.w\nw.w.w.w.\n.w.w.w.w\n........\n........\nb.b.b.b.\n.b.b.b.b\nb.b.b.b.\n";
    }
}
