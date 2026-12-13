package src.ca.sheridancollege.project;

/**
 * Represents a player in the game of War.
 *
 * @author max ivanov
 * @author chris mergelos
 */
public class WarPlayer extends Player {

    public WarPlayer(String name) {
        super(name);
    }

    @Override
    public void play() {
        System.out.println(getName() + " is playing.");
    }
}