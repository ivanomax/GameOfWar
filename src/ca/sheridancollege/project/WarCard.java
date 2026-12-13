package src.ca.sheridancollege.project;

/**
 * Represents a playing card in the game of War.
 *
 * @author max ivanov
 * @author chris mergelos
 */
public class WarCard extends Card {

    public WarCard(Value value, Suit suit) {
        super(value, suit);
    }

    @Override
    public String toString() {
        return getValue() + " of " + getSuit();
    }
}