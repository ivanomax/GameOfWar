package src.ca.sheridancollege.project;

import java.util.Scanner;

/**
 * Controls the gameplay for the game of War.
 *
 * @author max ivanov
 * @author chris mergelos
 */
public class WarGame extends Game {

    private GroupOfCards deck;

    public WarGame(String name) {
        super(name);
        deck = new GroupOfCards(52);
    }

    // Creates a standard deck without jokers
    public void createDeck() {
        for (Card.Suit suit : Card.Suit.values()) {
            for (Card.Value value : Card.Value.values()) {
                if (value != Card.Value.JOKER) {
                    deck.addCard(new WarCard(value, suit));
                }
            }
        }

        deck.shuffle();
    }

    /**
     * @author max ivanov
     */
    @Override
    public void play() {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to " + getName());

        System.out.print("Enter Player 1 name: ");
        WarPlayer p1 = new WarPlayer(input.nextLine());

        System.out.print("Enter Player 2 name: ");
        WarPlayer p2 = new WarPlayer(input.nextLine());

        getPlayers().add(p1);
        getPlayers().add(p2);

        createDeck();

        int round = 1;

        while (deck.getCards().size() >= 2) {
            System.out.println("\nRound " + round);
            System.out.println("Press Enter to draw cards.");
            input.nextLine();

            Card card1 = deck.removeCard();
            Card card2 = deck.removeCard();

            System.out.println(p1.getName() + " draws " + card1);
            System.out.println(p2.getName() + " draws " + card2);

            comparison(card1, card2, deck.getCards());

            round++;
        }

        declareWinner();
        input.close();
    }

    @Override
    public void declareWinner() {
        System.out.println("\nGame Over!");
        System.out.println("Final Score:");
        System.out.println(getPlayers().get(0).getName() + ": " + p1score);
        System.out.println(getPlayers().get(1).getName() + ": " + p2score);

        if (p1score > p2score) {
            System.out.println(getPlayers().get(0).getName() + " wins!");
        } else if (p2score > p1score) {
            System.out.println(getPlayers().get(1).getName() + " wins!");
        } else {
            System.out.println("The game is a draw!");
        }
    }

    public static void main(String[] args) {
        WarGame game = new WarGame("Game of War");
        game.play();
    }
}