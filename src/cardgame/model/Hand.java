package cardgame.model;
import cardgame.exception.OutOfCardsException;
import java.util.ArrayList;

public class Hand {
    private final ArrayList<Card> cards;

    public Hand() {
        this.cards = new ArrayList<>();
    }


    // To add a card to the end of the hand
    public void addCard(Card card) {
        cards.add(card);
    }


    // To remove a card from the hand
    public Card takeCard(int i) throws OutOfCardsException {
        Card card = showCard(i);
        cards.remove(i);
        return card;
    }


    // To show one card of the hand
    public Card showCard(int i) throws OutOfCardsException {
        if (cards.isEmpty()) {
            throw new OutOfCardsException("This hand is empty!");
        }
        return cards.get(i);
    }


    // Getters
    public int size() {return cards.size();}
    public boolean isEmpty() {return cards.isEmpty();}


    @Override
    // Print what's in the hand
    public String toString() {
        StringBuilder string = new StringBuilder();
        for (Card card: cards) {
            string.append(card + " | ");
        }

        return string.toString();
    }
}
