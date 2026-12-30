package cardgame.controller;
import cardgame.exception.OutOfCardsException;
import cardgame.model.Deck;
import cardgame.model.Hand;
import cardgame.model.Player;
import cardgame.model.RoundResult;
import cardgame.model.WarGame;

public class Test {
    public static void main(String[] args) {
        int shuffleTime = 10;
        Deck deck = new Deck();
        deck.printDeck();

        if (args.length > 0) {
            System.out.println("(shuffle time: " + args[0] + "x)");
            shuffleTime = Integer.parseInt(args[0]);
        }

        for (int i = 0; i < shuffleTime; i++) {
            deck.shuffle();
        }

        deck.printDeck();

        while(!deck.isEmpty()) {
            try {
                System.out.println(deck.draw());
            } catch (OutOfCardsException e) {
                System.out.print(e);
            }
        }

        try {
            System.out.println(deck.draw());
        } catch (OutOfCardsException e) {
            System.out.print(e);
        }

        Deck deck32 = new Deck(32);
        System.out.println("\n");
        deck32.printDeck();

        deck32.shuffle();

        Hand hand = new Hand();
        try {
            for (int i = 0; i < 5; i++) {
                hand.addCard(deck32.draw());
            }

            System.out.println(hand.showCard(0));

        } catch (OutOfCardsException e) {
            System.out.println(e);
        }

        System.out.println(hand);

        Player p1 = new Player("bob", hand);
        try{
            p1.getHand().takeCard(0);
        } catch(OutOfCardsException e) {
            System.out.println(e);
        }

        System.out.println(p1);
        System.out.println(p1.playerAndHand());

        // War
        System.out.println("\n#-------------------------------------------------------------#\n");
        p1 = new Player("p1");
        Player p2 = new Player("p2");

        WarGame game = new WarGame(p1, p2);
        Player[] players = game.getPlayers();

        try {
            game.deal(5);
            System.out.println(players[0].playerAndHand() + "\n" + players[1].playerAndHand() + "\n");

            while(!game.isOver()) {
                RoundResult result = game.playRound();
                System.out.println(result.cardsPlayed() + " -> " + result.winner());
            }
        } catch (OutOfCardsException e) {
            System.out.println(e);
        }

        System.out.println(game.getWinner());
    }
}
