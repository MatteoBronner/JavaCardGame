package cardgame.model;
import java.util.List;

// winner is null for a draw
public record RoundResult(List<Card> cardsPlayed, Player winner) {}
