public class Card {
   private String rank;
   private String suit;

    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }
    //getter for string
    public String getRank() {
        return rank;
    }
    //getter for suit
    public String getSuit() {
        return suit;
    }

}