package cardgame.model;
import cardgame.exception.OutOfCardsException;

public class WarGame {
    private final Player[] players = new Player[2];
    private boolean isEnded;

    public WarGame(Player p1, Player p2) {
        this.players[0] = p1;
        this.players[1] = p2;
        this.isEnded = false;
    }


    // Only ACE have a different strength from its number
    private int getStrength(Card card) {
        if (card.getRank() == Rank.ACE) {
            return 14;
        }
        return card.getRank().getNumber();
    }


    // Positive: a wins | negative: b wins | 0: tie
    private int compareCards(Card a, Card b) {
        return Integer.compare(getStrength(a), getStrength(b));
    }


    // Deal the same number of cards to each player (1 to 26)
    public void deal(int cardsPerPlayer) throws OutOfCardsException {
        if (!players[0].getHand().isEmpty() || !players[1].getHand().isEmpty()) {
            throw new IllegalStateException("Hands must be empty before dealing");
        }
        
        if (cardsPerPlayer < 1 || cardsPerPlayer > 26) {
            throw new IllegalArgumentException("Cards per player must be between 1 and 26: " + cardsPerPlayer);
        }

        Deck deck = new Deck();
        deck.shuffle();
        dealCards(deck, cardsPerPlayer * 2);
    }

    private void dealCards(Deck deck, int i) throws OutOfCardsException{
        while(i > 0) {
            players[i%2].getHand().addCard(deck.draw());
            i--;
        }
    }
}
