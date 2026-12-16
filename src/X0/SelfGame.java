package X0;

public class SelfGame extends Game {
    @Override
    public Player[] createPlayers() {
        Player[] players = new Player[2];
        players[0] = new SelfPlayer(PlayerType.X, this);
        players[1] = new SelfPlayer(PlayerType.O, this);
        return players;
    }
}
