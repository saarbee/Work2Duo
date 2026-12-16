package X0;
import java.util.Scanner;

public class UserPlayer extends Player {
    private Scanner scanner;

    public UserPlayer(PlayerType type, Game game, Scanner scanner) {
        super(type, game);
        this.scanner = scanner;
    }

    @Override
    public void run() {
        while (!game.getIsGameOver()) {
            if (game.getTurn() == type) {
                if (game.getFreeCells().isEmpty()) {
                    System.out.println("Board is full");
                    game.setGameOver(true);
                } else {
                    System.out.println("Enter row and column (1-5):");
                    int row = scanner.nextInt();
                    int col = scanner.nextInt();
                    Cell cell= new Cell(row - 1, col - 1);
                    if (!game.makeMove(type, cell)) {
                        System.out.println("Illegal cell, try again");
                    }
                }
            } else {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    return;
                }
            }
        }
    }

}
