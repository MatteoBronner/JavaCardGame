package cardgame.model;
import cardgame.exception.OutOfCardsException;
import java.util.ArrayList;
import java.util.Random;

public class Deck {
    private final ArrayList<Card> listOfCards = new ArrayList<>();
    private final Random random = new Random();

    public Deck() {
        fillDeck();
    }


    // Fill the deck with 52 cards (following the rules of a normal playing-card deck)
    private void fillDeck() {
        for (Suit suit: Suit.values()){
            for(Rank rank: Rank.values()) {
                listOfCards.add(new Card(rank, suit));
            }
        }
    }


    // Shuffle de deck (fisher-)
    public void shuffle() {
        for (int i = listOfCards.size() - 1; i > 0; i--){
            int j = random.nextInt(i+1);
            Card temp = listOfCards.get(i);

            listOfCards.set(i, listOfCards.get(j));
            listOfCards.set(j, temp);
        }
    }


    // Remove and return the top card of the deck
    public Card draw() throws OutOfCardsException {
        if (listOfCards.isEmpty()) {
            throw new OutOfCardsException("This deck is empty!");
        }

        return listOfCards.removeFirst();
    }


    // Getters
    public boolean isEmpty() {return listOfCards.isEmpty();}
    public int size() {return listOfCards.size();}

    
    // Print the deck in columns of thirteen lines (four columns for a full deck)
    public void printDeck() {
        int rows = 13;

        for (int row = 0; row < rows; row++) {
            for (int i = row; i < listOfCards.size(); i += rows) {
                System.out.print(String.format("%02d: %-23s", i + 1, listOfCards.get(i)));
            }
            System.out.println();
        }

        System.out.println();
    }
}
