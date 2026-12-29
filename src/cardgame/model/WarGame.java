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


    // Play one round: positive -> players[0] wins | negative -> players[1] wins | 0 -> draw (neither can continue a tie)
    public int playRound() throws OutOfCardsException {
        if (players[0].getHand().isEmpty() || players[1].getHand().isEmpty()) {
            throw new IllegalStateException("Both players need cards to play a round");
        }

        ArrayList<Card> pile = new ArrayList<>();

        pile.add(players[0].getHand().takeCard(0));
        pile.add(players[1].getHand().takeCard(0));

        return resolvePile(pile);
    }


    // Compare the last card played by each player: the winner takes the pile, or the tie rule applies
    // Same return values as playRound()
    private int resolvePile(ArrayList<Card> pile) throws OutOfCardsException {
        int result = compareCards(pile.get(pile.size() - 2), pile.get(pile.size() - 1));

        if (result > 0) {
            giveCards(players[0], pile);
        }

        else if (result < 0) {
            giveCards(players[1], pile);
        }

        else {
            return tie(pile);
        }

        return result;
    }


    private int tie(ArrayList<Card> pile) throws OutOfCardsException {
        Hand hand0 = players[0].getHand();
        Hand hand1 = players[1].getHand();

        // Nobody can continue: each player takes their own cards back
        if (hand0.size() < 2 && hand1.size() < 2) {
            for (int i = 0; i < pile.size(); i++) {
                players[i%2].getHand().addCard(pile.get(i));
            }
            return 0;
        }

        // Only one player can continue: they win everything
        if (hand0.size() < 2) {
            addRemainingCards(hand0, pile);
            giveCards(players[1], pile);
            return -1;
        }

        if (hand1.size() < 2) {
            addRemainingCards(hand1, pile);
            giveCards(players[0], pile);
            return 1;
        }

        pile.add(players[0].getHand().takeCard(0));
        pile.add(players[1].getHand().takeCard(0));
        pile.add(players[0].getHand().takeCard(0));
        pile.add(players[1].getHand().takeCard(0));

        return resolvePile(pile);
    }


    private void addRemainingCards(Hand hand, ArrayList<Card> pile) throws OutOfCardsException {
        while (!hand.isEmpty()) {
            pile.add(hand.takeCard(0));
        }
    }


    private void giveCards(Player player, ArrayList<Card> pile) {
        Collections.shuffle(pile);

        for (Card card: pile) {
            player.getHand().addCard(card);
        }
    }
}
