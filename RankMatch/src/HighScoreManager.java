import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;

public class HighScoreManager {
    public void saveScore(String name, int matchesRequired, double score) {
        try {
            //attempts to create the new blank file
            FileWriter writer = new FileWriter("highscores.txt", true);
            //write each players name, match count and score with commas seperating them
            // \n moves on to the next player
            writer.write(name + "," + matchesRequired + "," + score + "\n");
            //closes the file after writing is finished
            writer.close();
            //error handling
        } catch (IOException e) {
            System.out.println("Error saving score.");
        }

        }
    public void displayScores() {
        try {
            //filereader opens the high score file and bufferedreader reads it line by line
            BufferedReader reader = new BufferedReader(new FileReader("highscores.txt"));
            //This stores each line as it is read
            String line;
            //reader.readline reads the next line in the file
            //!null means that the loop keeps going while there is another line to read
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error reading scores.");
        }

    }
    public void displayLeaderboards() {
        ArrayList<String[]> twoMatchScores = new ArrayList<>();
        ArrayList<String[]> threeMatchScores = new ArrayList<>();
        ArrayList<String[]> fourMatchScores = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader("highscores.txt"));

            String line;
            //split seperates the information that is saved at each comma
            //details[0] is the players name
            //details[1] is the number of matches
            //details[2] is the players score
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                //if statement is used to put each record into the correct list
                if (details[1].equals("2")) {
                    twoMatchScores.add(details);
                } else if (details[1].equals("3")) {
                    threeMatchScores.add(details);
                } else if (details[1].equals("4")) {
                    fourMatchScores.add(details);
                }
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error reading high scores.");
        }
        //parsedouble is used to conver the player score from a number into text
        //doublecompare compares the two scores
        //b[2] comes before a[2] so the highest score is displayed at the top
        twoMatchScores.sort((a, b) ->
                Double.compare(Double.parseDouble(b[2]), Double.parseDouble(a[2])));

        threeMatchScores.sort((a, b) ->
                Double.compare(Double.parseDouble(b[2]), Double.parseDouble(a[2])));

        fourMatchScores.sort((a, b) ->
                Double.compare(Double.parseDouble(b[2]), Double.parseDouble(a[2])));

        System.out.println("\n--- 2 Match Leaderboard ---");
        displayTopFive(twoMatchScores);

        System.out.println("\n--- 3 Match Leaderboard ---");
        displayTopFive(threeMatchScores);

        System.out.println("\n--- 4 Match Leaderboard ---");
        displayTopFive(fourMatchScores);
    }

    private void displayTopFive(ArrayList<String[]> scores) {

        int limit = Math.min(scores.size(), 5);

        for (int i = 0; i < limit; i++) {
            String[] details = scores.get(i);

            System.out.println("Player: " + details[0]
                    + " | Matches: " + details[1]
                    + " | Score: " + details[2]);
        }
    }


}
