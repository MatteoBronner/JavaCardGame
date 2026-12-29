package cardgame.exception;

public class DeckFullException extends Exception {
    public DeckFullException() {
        super("This deck is already full!");
    }
}