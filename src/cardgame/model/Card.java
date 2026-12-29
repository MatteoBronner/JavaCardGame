package cardgame.model;
public class Card{
    private final Rank rank;
    private final Suit suit;

    public Card(Rank rank, Suit suit) {
        this.rank = rank;
        this.suit = suit;
    }

    // Getters
    public Rank getRank() {return this.rank;}
    public Suit getSuit() {return this.suit;}

    @Override
    // To print a card (ex: AS of HEART)
    public String toString() {
        return rank + " of " + suit + " (" + this.getRank().getNumber() + ")";
    }
}