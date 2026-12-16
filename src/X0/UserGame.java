package X0;
import java.util.Scanner;

public class UserGame extends Game {
    private Scanner scanner;

    public UserGame(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Player[] createPlayers() {
        Player[] players = new Player[2];
        players[0] = new UserPlayer(PlayerType.X, this, scanner);
        players[1] = new SelfPlayer(PlayerType.O, this);
        return players;
    }
}
