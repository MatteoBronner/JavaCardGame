package cardgame.model;
import cardgame.exception.OutOfCardsException;
import cardgame.exception.DeckFullException;
import java.util.ArrayList;
import java.util.Random;

public class Deck {
    private final ArrayList<Card> listOfCards = new ArrayList<>();
    private final Random random = new Random();
    private final int maxSize; // 52: standard 52 cards deck | 32: standard 32 cards deck | other: custom deck (need to be fill by hand)

    // Constructor: default 52 cards deck
    public Deck() {
        this(52);
    }

    public Deck(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Deck size must be strictly positive: " + size);
        }

        this.maxSize = size;
        fillDeck();
    }


    // Fill the deck with 52 cards (following the rules of a normal playing-card deck)
    private void fillDeck52() {
        for (Suit suit: Suit.values()){
            for(Rank rank: Rank.values()) {
                listOfCards.add(new Card(rank, suit));
            }
        }
    }


    // Fill the deck with only: 7 to KING + ACE (8 cards per suit)
    private void fillDeck32() {
        for (Suit suit: Suit.values()) {
            listOfCards.add(new Card(Rank.ACE, suit));

            for (int i = 7; i <= 13; i++) {
                listOfCards.add(new Card(Rank.getRankByNumber(i), suit));
            }
        }
    }


    // Fill the deck if empty (work only for standard decks)
    public void fillDeck() {
        if (this.isEmpty()) {
            if(maxSize == 52) {
                fillDeck52();
            }

            else if(maxSize == 32) {
                fillDeck32();
            }
        }
    }


    // Add a given card to the deck
    public void addCard(Card card) throws DeckFullException{
        if(this.size() == this.maxSize) {
            throw new DeckFullException();
        }

        this.listOfCards.add(card);
    }


    // Shuffle the deck (Fisher-Yates)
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
    public int getMaxSize(){return this.maxSize;}

    
    // Print the deck with one column per suit, for standards sizes
    public void printDeck() {
        int rows = 13;

        if (maxSize == 32) {
            rows = 8;
        }

        for (int row = 0; row < rows; row++) {
            for (int i = row; i < listOfCards.size(); i += rows) {
                System.out.print(String.format("%02d: %-23s", i + 1, listOfCards.get(i)));
            }
            System.out.println();
        }

        System.out.println();
    }
}
