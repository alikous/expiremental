/**
 * Enum representing the ranks of cards in a standard deck.
 * Each rank has an associated Blackjack value.
 */
public enum Rank {
    TWO(2), THREE (3), FOUR(4), FIVE(5), SIX(6),
    SEVEN(7), EIGHT (8),NINE(9), TEN(10), 
    JACK (10), QUEEN (10), KING(10), ACE(11);

    // internal object because of "private"
    // unchanging value because of "final"
    private final int cardValue;

    /**
     * Constructor to assign Blackjack value to the rank.
     * 
     * @param value Integer value of the rank in Blackjack.
     */
    Rank(int passedValue){
        this.cardValue = passedValue;
    }

    /**
     * Returns the Blackjack value of the rank.
     * 
     * @return int Blackjack value.
     */
    public int getCardValue(){
        return this.cardValue;
    }
}