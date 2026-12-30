package cardgame.model;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import cardgame.exception.OutOfCardsException;

public class WarGame {
    private final Player[] players = new Player[2];

    private static final int MAX_ROUNDS = 1000;
    private int roundsPlayed = 0;

    public WarGame(Player p1, Player p2) {
        this.players[0] = p1;
        this.players[1] = p2;
    }


    // Getters
    public Player[] getPlayers() {return this.players.clone();}
    public int getRoundsPlayed() {return this.roundsPlayed;}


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

        this.roundsPlayed = 0;

        Deck deck = new Deck();
        deck.shuffle();

        int i = 2*cardsPerPlayer;
        while(i > 0) {
            players[i%2].getHand().addCard(deck.draw());
            i--;
        }
    }


    // Play one round: positive -> players[0] wins | negative -> players[1] wins | 0 -> draw (neither can continue a tie)
    public RoundResult playRound() throws OutOfCardsException {
        if (players[0].getHand().isEmpty() || players[1].getHand().isEmpty()) {
            throw new IllegalStateException("Both players need cards to play a round");
        }

        this.roundsPlayed++;
        ArrayList<Card> pile = new ArrayList<>();

        pile.add(players[0].getHand().takeCard(0));
        pile.add(players[1].getHand().takeCard(0));

        int result = resolvePile(pile);
        Player winner = null;

        if (result > 0) {
            winner = players[0];
        }

        else if (result < 0) {
            winner = players[1];
        }

        return new RoundResult(List.copyOf(pile), winner);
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
        ArrayList<Card> shuffled = new ArrayList<>(pile);
        Collections.shuffle(shuffled);

        for (Card card: shuffled) {
            player.getHand().addCard(card);
        }
    }


    // Check if a game is over or won
    public boolean isOver() {
        Hand p1Hand = players[0].getHand();
        Hand p2Hand = players[1].getHand();

        return p1Hand.isEmpty() || p2Hand.isEmpty() || roundsPlayed >= MAX_ROUNDS;
    }


    // Return the winner or null for a tie
    public Player getWinner() {
        if (!isOver()) {
            throw new IllegalStateException("The game is not over yet!");
        }

        Player winner = null;
        Hand p1Hand = players[0].getHand();
        Hand p2Hand = players[1].getHand();

        if (p1Hand.size() > p2Hand.size()) {
            winner = players[0];
        }

        if (p1Hand.size() < p2Hand.size()) {
            winner = players[1];
        }

        return winner;
    }
}
