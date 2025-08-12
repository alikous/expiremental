import java.util.*;

/**
 * Represents a hand of cards for a player or dealer in Blackjack.
 */
public class Hand {
    private List<Card> cards;

    /**
     * Constructs an empty hand.
     */
    public Hand() {
        // initialize the card list
    }

    /**
     * Adds a card to the hand.
     * 
     * @param card The card to add.
     */
    public void addCard(Card card) {
        // add card to hand
    }

    /**
     * Calculates the total Blackjack value of the hand,
     * accounting for Ace flexibility.
     * 
     * @return int hand value.
     */
    public int getValue() {
        // placeholder for value calculation
        return 0;
    }

    /**
     * Returns the list of cards in the hand.
     * 
     * @return List of Card objects.
     */
    public List<Card> getCards() {
        // return the cards
        return null;
    }

    /**
     * Checks if the hand is a blackjack (21 with two cards).
     * 
     * @return true if blackjack, false otherwise.
     */
    public boolean isBlackjack() {
        return false;
    }

    /**
     * Checks if the hand is busted (value > 21).
     * 
     * @return true if busted, false otherwise.
     */
    public boolean isBusted() {
        return false;
    }
}
