import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

// Importing the scanner for the main class

public class Main {

    public static void main(String[] args) {

        // Creating the scanner for the main class
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to RankMatch!");

        // Creating the multiplayer option in the menu
        System.out.println("How many players are playing? (1-4)");
        int numberOfPlayers = input.nextInt();

        // Validation so that the user doesn't input too many players
        while (numberOfPlayers < 1 || numberOfPlayers > 4) {
            System.out.println("Invalid selection! Please choose between 1 and 4 players.");
            numberOfPlayers = input.nextInt();
        }

        // Ensures that there are no leftover empty lines
        input.nextLine();

        // Stores the players as a list within the game
        ArrayList<Player> players = new ArrayList<>();
        HighScoreManager highScoreManager = new HighScoreManager();

        // Loop through each player
        for (int i = 0; i < numberOfPlayers; i++) {

            System.out.println("Player " + (i + 1) + ":");

            System.out.println("Please enter your name: ");
            String name = input.nextLine();
            //creating the random number generator for level 7
            Random random = new Random();
            String rank;
            int matchesRequired;
            int guess;
            //check to see if the player is the computer
            //equals.ignorecase means that no matter what what computer is typed the algorithm recognises it
            if (name.equalsIgnoreCase("Computer")) {
                System.out.println("Computer is choosing...");
                //making sure the computer can only choose between 2,3 and 4
                matchesRequired = random.nextInt(3) + 2;
                String[] ranks = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
                //this line is used to make the computer choose a random position within the array
                rank = ranks[random.nextInt(ranks.length)];
                //generates a prediction between 1 and 52
                guess = random.nextInt(52) + 1;
                //allows me to see what the computer has chosen for testing reasons
                System.out.println("Computer chose rank: " + rank);
                System.out.println("Computer chose matches: " + matchesRequired);
                System.out.println("Computer guessed: " + guess);
            } else {

                // Asking the user for their name and their target rank, then performing validation
                System.out.println("Please enter your target rank (A, 2-10, J, Q, K):");
                rank = input.nextLine().toUpperCase();

                while (!rank.matches("A|[2-9]|10|J|Q|K")) {
                    System.out.println("Invalid rank! Please enter A, 2-10, J, Q or K:");
                    rank = input.nextLine().toUpperCase();
                }

                // Asking for how many matches the user wants and performing a validation check
                System.out.println("How many matches do you want?");
                matchesRequired = input.nextInt();

                while (matchesRequired < 2 || matchesRequired > 4) {
                    System.out.println("Invalid selection! Please choose 2, 3 or 4.");
                    System.out.println("How many matches do you want?");
                    matchesRequired = input.nextInt();
                }

                System.out.println("Enter your guess for the number of cards:");
                guess = input.nextInt();

                while (guess < 1) {
                    System.out.println("Invalid guess! Please enter a number greater than 0:");
                    guess = input.nextInt();
                }

                // Clears the leftover newline before the next player's name
                input.nextLine();


            }
            //displaying player details
            System.out.println("\n--- Player Details ---");
            System.out.println("Player: " + name);
            System.out.println("Target rank: " + rank);
            System.out.println("Matches required: " + matchesRequired);
            System.out.println("Your guess: " + guess);

            // Connecting the game class with the main class
            Game game = new Game();
            double playerScore = game.playGame(rank, matchesRequired, guess);

            // Connecting the player class with the main class for multiplayer
            Player player = new Player(name, playerScore);

            // Displays the player name and score using the getters
            System.out.println("Player name: " + player.getName());
            System.out.println("Player score: " + player.getScore());

            // Adding the player to the ArrayList
            players.add(player);
            highScoreManager.saveScore(name, matchesRequired, playerScore);
        }

        // Display the winner out of all the players
        Player winner = players.get(0);

        for (int i = 1; i < numberOfPlayers; i++) {

            Player currentPlayer = players.get(i);

            if (currentPlayer.getScore() > winner.getScore()) {
                winner = currentPlayer;
            }
        }

        // Displaying the winner
        System.out.println("The winner is " + winner.getName());
        System.out.println("The winning score is " + winner.getScore());
        System.out.println("Would you like to view the high scores? (yes/no)");
        String choice = input.nextLine();

        if (choice.equalsIgnoreCase("yes")) {
            highScoreManager.displayScores();
        }
        System.out.println("Would you like to view the leaderboards? (yes/no)");
        String leaderboardChoice = input.nextLine();

        if (leaderboardChoice.equalsIgnoreCase("yes")) {
            highScoreManager.displayLeaderboards();
        }

        input.close();
    }
}
