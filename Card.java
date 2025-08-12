/*
    Define the Card Values for Blackjack
    Assign numerical values to each card rank 
    Face cards (Jack, Queen, King) count as 10
    number cards as their number
    and Aces can be 1 or 11 depending on the hand.
*/

/**
 * Class representing a playing card with a suit and rank.
 */
public class Card {
    private final Suit suit;
    private final Rank rank;

    /**
     * Constructs a Card with given suit and rank.
     * 
     * @param suit The suit of the card.
     * @param rank The rank of the card.
     */
    public Card(Suit passedSuit, Rank passedRank) {
        this.suit = passedSuit;
        this.rank = passedRank;
    }

    /**
     * Returns the suit of the card.
     * 
     * @return Suit enum value.
     */
    public Suit getSuit() {
        return suit;
    }

    /**
     * Returns the rank of the card.
     * 
     * @return Rank enum value.
     */
    public Rank getRank() {
        return rank;
    }

    /**
     * Returns the Blackjack value of the card's rank.
     * 
     * @return int Blackjack value.
     */
    public int getValue() {
        return rank.getCardValue();
    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}
