package cardgame.model;

public class Player {
    private final String name;
    private final Hand hand;

    public Player() {
        this("John Doe");
    }

    public Player(String name) {
        this(name, new Hand());
    }

    public Player(String name, Hand hand) {
        this.name = name;
        this.hand = hand;
    }

    // Getters
    public String getName(){return this.name;}
    public Hand getHand(){return this.hand;}

    @Override
    public String toString() {
        return this.name;
    }

    public String playerAndHand() {
        return this.name + ": " + this.hand;
    }
}
