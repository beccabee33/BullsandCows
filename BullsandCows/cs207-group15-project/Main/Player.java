import java.io.*;

import org.junit.function.ThrowingRunnable;

public class Player {
    private String name;
    private int codesDeciphered;
    private int codesAttempted;
    private int totalBulls;
    private int totalCows;
    private int totalGuesses;
    public ThrowingRunnable displayStatsFromFile;

    public Player(String name) {
        this.name = name;
        this.codesDeciphered = 0;
        this.codesAttempted = 0;
        this.totalBulls = 0;
        this.totalCows = 0;
        this.totalGuesses = 0;
    }

    public String getName() { return name; }
    public void incrementDeciphered() { codesDeciphered++; }
    public void incrementAttempted() { codesAttempted++; }
    public void addBulls(int bulls) { totalBulls += bulls; }
    public void addCows(int cows) { totalCows += cows; }
    public void addGuess() { totalGuesses++; }
    public int getBulls(){return totalBulls;}
    public int getCows(){return totalCows;}
    public int getGuess(){return totalGuesses;}
    public int getAttempted(){return codesAttempted;}
    public int getDeciphered(){return codesDeciphered;}

    public void saveStats() {
        try {
            FileWriter writer = new FileWriter("Resources/" + name + "_stats.txt");
            writer.write("Player: " + name + "\n");
            writer.write("Codes Deciphered: " + codesDeciphered + "\n");
            writer.write("Codes Attempted: " + codesAttempted + "\n");
            writer.write("Total Bulls: " + totalBulls + "\n");
            writer.write("Total Cows: " + totalCows + "\n");
            writer.write("Total Guesses: " + totalGuesses + "\n");


            double accuracy = (double) (totalBulls + totalCows) / Math.max(totalGuesses * 8, 1) * 100;
            writer.write("Accuracy: " + String.format("%.2f", accuracy) + "%\n");
            
            writer.close();
            System.out.println("Player stats saved.");
        } catch (IOException e) {
            System.out.println("Error saving player stats.");
        }
    }

    public static Player loadPlayerFromFile(String name) {
        File file = new File("Resources/" + name + "_stats.txt");

        if (!file.exists()) {
            System.out.println("No saved stats found for '" + name + "'. Creating a new player.");
            return new Player(name);
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            int codesDeciphered = 0;
            int codesAttempted = 0;
            int totalBulls = 0;
            int totalCows = 0;
            int totalGuesses = 0;

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Codes Deciphered:")) {
                    codesDeciphered = Integer.parseInt(line.split(": ")[1]);
                } else if (line.startsWith("Codes Attempted:")) {
                    codesAttempted = Integer.parseInt(line.split(": ")[1]);
                } else if (line.startsWith("Total Bulls:")) {
                    totalBulls = Integer.parseInt(line.split(": ")[1]);
                } else if (line.startsWith("Total Cows:")) {
                    totalCows = Integer.parseInt(line.split(": ")[1]);
                } else if (line.startsWith("Total Guesses:")) {
                    totalGuesses = Integer.parseInt(line.split(": ")[1]);
                }
            }

            Player player = new Player(name);
            player.codesDeciphered = codesDeciphered;
            player.codesAttempted = codesAttempted;
            player.totalBulls = totalBulls;
            player.totalCows = totalCows;
            player.totalGuesses = totalGuesses;

            System.out.println("Player stats loaded successfully for '" + name + "'.");
            return player;

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading stats for '" + name + "'. Creating a new player.");
            return new Player(name);
        }
    }


    public static void displayStatsFromFile(String name) {
        File file = new File("Resources/" + name + "_stats.txt");

        if (!file.exists()) {
            System.out.println("No stats found for player '" + name + "'.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            System.out.println("\n=== Player Statistics (From File) ===");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("=====================================\n");
        } catch (IOException e) {
            System.out.println("Error reading player stats file.");
        }
    }


}
