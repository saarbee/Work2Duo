package X0;
import java.util.List;
import java.util.Random;

public class Player extends Thread {
    protected PlayerType type;
    protected Game game;

    public Player(PlayerType type, Game game) {
        this.type = type;
        this.game = game;
        {

        }
    }
}
