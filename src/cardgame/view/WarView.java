package cardgame.view;
import cardgame.model.WarGame;
import java.util.List;
import cardgame.model.Player;
import cardgame.model.RoundResult;
import cardgame.model.Card;

public class WarView {
    private final WarGame game;

    
    public WarView(WarGame game) {
        this.game = game;
    }


    public void showStart() {
        Player[] players = game.getPlayers();
        System.out.println("players:\n - player1: " + players[0] + 
                           "\n - player2: " + players[1] +
                           "\n (" + players[0].getHand().size() + " cards per player)");
    }


    public void showRound(RoundResult result) {
        Player[] players = game.getPlayers();
        List<Card> cards = result.cardsPlayed();

        System.out.println("\n--- Round " + game.getRoundsPlayed() + " ---");

        // Face-up cards only: after each tie, one pair is face down
        for (int i = 0; i + 1 < cards.size(); i += 4) {
            if (i > 0) {
                System.out.println("Tie! One card each face down, then:");
            }

            System.out.println(players[0] + ": " + cards.get(i) + "  |  " + players[1] + ": " + cards.get(i + 1));
        }

        if (result.winner() == null) {
            System.out.println("Draw: everyone takes their cards back");
        }

        else {
            System.out.println(result.winner() + " wins the round");
        }

        System.out.println("Cards left: " + players[0].getHand().size() + " - " + players[1].getHand().size());
    }


    public void showEnd() {
        Player winner = game.getWinner();

        if(winner != null) {
            System.out.println("Congratulations " + winner + " you have won this game!");
        }

        else {
            System.out.println("it's a tie!");
        }
    }
}
