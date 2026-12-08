public class Player {
    //storing the players name in the player class only
    private String name;
    //storing the player score in the player class only as a double
    private double score;
    //returning the players name and score using getter methods
    public Player(String name, double score) {
        this.name = name;
        this.score = score;
    }
    public String getName() {
        return name;
    }
    public double getScore() {
        return score;
    }
}
