package cardgame.controller;
import cardgame.exception.OutOfCardsException;
import cardgame.model.Deck;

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
    }
}
