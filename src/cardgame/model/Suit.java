package cardgame.model;
public enum Suit {
    HEART(Colour.RED),
    DIAMOND(Colour.RED),
    CLUB(Colour.BLACK),
    SPADE(Colour.BLACK);

    public enum Colour {RED, BLACK};
    private final Colour colour;

    Suit(Colour colour) {
        this.colour = colour;
    }

    public Colour getColour() {
        return colour;
    }
}
