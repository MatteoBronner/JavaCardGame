package cardgame.model;
import java.util.ArrayList;
import java.util.Collections;

import cardgame.exception.OutOfCardsException;

public class WarGame {
    private final Player[] players = new Player[2];
    private boolean isEnded;

    public WarGame(Player p1, Player p2) {
        this.players[0] = p1;
        this.players[1] = p2;
        this.isEnded = false;
    }

    public Player[] getPlayers() {
        return this.players.clone();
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

        int i = 2*cardsPerPlayer;
        while(i > 0) {
            players[i%2].getHand().addCard(deck.draw());
            i--;
        }
    }


    // Play one round: positive -> players[0] win | negative -> players[1] win | 0 -> tie (not implemented yet)
    public int playRound() throws OutOfCardsException {
        if (players[0].getHand().isEmpty() || players[1].getHand().isEmpty()) {
            throw new IllegalStateException("Both players need cards to play a round");
        }

        ArrayList<Card> pile = new ArrayList<>();

        pile.add(players[0].getHand().takeCard(0));
        pile.add(players[1].getHand().takeCard(0));

        int result = compareCards(pile.get(0), pile.get(1));

        if (result > 0) {
            giveCards(players[0], pile);
        }

        else if (result < 0) {
            giveCards(players[1], pile);
        }

        else {
            players[0].getHand().addCard(pile.get(0));
            players[1].getHand().addCard(pile.get(1));
        }

        return result;
    }

    private void giveCards(Player player, ArrayList<Card> pile) {
        Collections.shuffle(pile);

        for (Card card: pile) {
            player.getHand().addCard(card);
        }
    }
}
