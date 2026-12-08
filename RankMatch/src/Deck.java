import java.util.ArrayList;
import java.util.Collections;

public class Deck {

    private ArrayList<Card> cards;

    public Deck() {
        cards = new ArrayList<>();

        String[] ranks = {"A", "2", "3", "4", "5", "6",
                "7", "8", "9", "10", "J", "Q", "K"};

        String[] suits = {"Spades", "Hearts", "Diamonds", "Clubs"};

        for( String rank : ranks ) {
            for( String suit : suits ) {
                Card newCard = new Card(rank, suit);
                cards.add(newCard);
            }
        }
    }
    public void shuffleDeck() {
        Collections.shuffle(cards);
    }
    public Card dealCard() {
        return cards.remove(0);
    }
    public int getDeckSize() {
        return cards.size();
    }
}
