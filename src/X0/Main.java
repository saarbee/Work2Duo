package X0;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1 - computer vs computer, 2 - you vs computer");
        int choice = scanner.nextInt();

        Game game;
        if (choice == 1) {
            game = new SelfGame();
        } else {
            game = new UserGame(scanner);
        }
        Player[] players = game.createPlayers();

        players[0].start();
        players[1].start();

        players[0].join();
        players[1].join();

        if(game.getWinner()!=null){
            System.out.println("Player " + game.getWinner() + " won!");
        }else{
            System.out.println("ITS A TIE");
        }
    }
}
