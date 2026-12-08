public class Game {

    public double playGame(String targetRank, int matchesRequired, int guess) {

        // Make sure that a new deck is created at the start of each game
        Deck deck = new Deck();

        // Make sure the deck is shuffled each time
        deck.shuffleDeck();
        int matchesFound = 0;
        int cardsDealt = 0;

        while (matchesFound < matchesRequired) {

            Card dealtCard = deck.dealCard();
            cardsDealt++;

            // comparing the card that was dealt to the target rank
            if (dealtCard.getRank().equals(targetRank)) {
                matchesFound++;
            }
        }

        // returning the results as the loop finishes
        System.out.println("Required matches found!");
        System.out.println("Cards dealt: " + cardsDealt);

        // Calculating the player's score to one decimal place
        double score = Math.abs(guess - cardsDealt) / (double) matchesRequired;

        System.out.printf("Your score is: %.1f%n", score);
        return score;
    }
}