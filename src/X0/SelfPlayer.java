package X0;

import java.util.List;
import java.util.Random;

public class SelfPlayer extends Player {
    private Random random = new Random();

    public SelfPlayer(PlayerType type, Game game) {
        super(type, game);
    }

    @Override
    public void run() {
        while (!game.getIsGameOver()) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                return;
            }

            synchronized (game) {
                if (!game.getIsGameOver() && game.getTurn() == type) {
                    List<Cell> freeCells = game.getFreeCells();
                    if (freeCells.isEmpty()) {
                        System.out.println("Board is full");
                        game.setGameOver(true);
                    } else {
                        int index = random.nextInt(freeCells.size());
                        Cell cell = freeCells.get(index);
                        game.makeMove(type, cell);
                    }
                }
            }
        }
    }
}
