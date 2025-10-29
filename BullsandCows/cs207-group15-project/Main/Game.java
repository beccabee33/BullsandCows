import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game {
    public static void playGame(String secretCode, Player player) {

        Scanner input = new Scanner(System.in);
        char[] arrayofCode = secretCode.toCharArray();
        boolean letters = true; //assumes code is letters

        for (char c : secretCode.toCharArray()) { //confirms if player chose word or number
            if (!(c >= 'A' && c <= 'Z') && !(c >= 'a' && c <= 'z')) {
                letters = false;
            }
        }

        boolean done = false; //waits for correct decipher
        int guessCount = 0;
        player.incrementAttempted(); //Track attempted code

        while (!done) {
            System.out.print("Guess " + (guessCount+1) + ":");
            String guess = input.nextLine();

            if (guess.length() != 4) { //Scenario: player enters a guess with an invalid length
                System.out.println("Invalid length of guess");
                continue;
            }

            boolean valid = true;
            if (letters) { //Scenario: player enters an invalid guess for a letters code
                for (char c : guess.toCharArray()) {
                    if (!(c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z')) {
                        valid = false;
                        break;
                    }
                }
            } else { //Scenario: player enters an invalid guess for a numbers code
                for (char c : guess.toCharArray()) {
                    if (!(c >= '0' && c <= '9')) {
                        valid = false;
                        break;
                    }
                }
            }

            if (!valid) {
                if (letters) {
                    System.out.println("Invalid Guess letters only");
                } else {
                    System.out.println("Invalid Guess numbers only");
                }
            }

            guessCount++;
            player.addGuess(); //Track guess

            char[] guessArray = guess.toCharArray();
            int bulls = 0;
            int cows = 0;

            for (int i = 0; i < 4; i++) { //find bulls
                if (guessArray[i] == arrayofCode[i]) {
                    bulls++;
                }
            }

            for (int i = 0; i < 4; i++) { //find cows
                for (int j = 0; j < 4; j++) {
                    if (guessArray[i] == arrayofCode[j]) {
                        cows++;
                    }
                }
            }
            cows = cows - bulls; //kill cows that are bulls

            player.addBulls(bulls); //Track bulls
            player.addCows(cows); //Track cows

            System.out.println("Bulls: " + bulls);
            System.out.println("Cows: " + cows);
            System.out.println("Player Stats: Guesses: " + (guessCount+1));
            
            if (bulls == 4) {
                done = true;
                player.incrementDeciphered(); //Tracks deciphered code
                System.out.println("Player Stats: \n" +"Guesses: " + (guessCount+1) +"\n    Codes deciphered: 1");
                break;
            }
            System.out.println("If you wish to exit and save your code for another time, type exit.");
            System.out.println("If you wish to give up and reveal the solution, type 'show'.");
            System.out.println("Otherwise, press enter to continue.");
            String choice = input.nextLine();

            if (choice.equals("exit")) {
                SecretCode.saveToFile(secretCode, player.getName());
                break;
            } else if (choice.equalsIgnoreCase("show")) {
                System.out.println("The secret code is: " + secretCode);
                System.out.println("Game over.");
                break;
            }
        }

        player.saveStats(); //Saves stats at the end
    }

    public static void startGame() throws IOException {
        try {
            Scanner input = new Scanner(System.in);

            System.out.print("Enter your name: ");
            String playerName = input.nextLine();

            System.out.println("Would you like to view your previous stats before starting the game? (yes/no)");
            String viewStats = input.nextLine();

            if (viewStats.equalsIgnoreCase("yes")) {
                Player.displayStatsFromFile(playerName);
            }

            System.out.println("Would you like to view the leaderboard before starting the game? (yes/no)");
            String viewLeaderboard = input.nextLine();
            if (viewLeaderboard.equalsIgnoreCase("yes")) {
                showLeaderboard();
            }

            Player player = Player.loadPlayerFromFile(playerName);

            String secretCode = "";
            boolean valid = false;

            while (!valid) {
                System.out.println("Enter new or load for the type of secret code you want>>");
                String choice = input.nextLine();

                if (choice.equals("load")) {
                    String loadedCode = SecretCode.LoadFromFile();
                    if (loadedCode != null) {
                        secretCode = loadedCode;
                        valid = true;
                        System.out.println("Loaded secret code: " + secretCode);
                    }
                } else if (choice.equals("new")) {
                    while (!valid) {
                        System.out.println("Enter number or word for the type of new secret code you want>>");
                        String choice2 = input.nextLine();
                        if (choice2.equals("number")) {
                            int num_code = SecretCode.generate_number();
                            secretCode = String.valueOf(num_code);
                            valid = true;
                        } else if (choice2.equals("word")) {
                            String letter_code = SecretCode.generate_string();
                            secretCode = (letter_code);
                            valid = true;
                        } else {
                            System.out.println("Invalid type of secret code. Choose word or number");
                        }
                    }
                } else {
                    System.out.println("Invalid type of secret code. Choose word or number");
                }
            }
            System.out.println("Generated secret code: " + secretCode);

            Game.playGame(secretCode, player);
        } catch (Exception e) {
            System.out.println("Error: Array out of bounds, Exiting game...");
        }
    }


    static class PlayerScore {
    String name;
    int deciphered;
    int attempted;
    double successRate;

    PlayerScore(String name, int deciphered, int attempted) {
        this.name = name;
        this.deciphered = deciphered;
        this.attempted = attempted;
        this.successRate = (attempted > 0) ? (double) deciphered / attempted : 0.0;
    }
}


    public static void showLeaderboard() {
        File folder = new File("Resources");
        File[] files = folder.listFiles((dir, name) -> name.endsWith("_stats.txt"));

        if (files == null || files.length == 0) {
            System.out.println("No player stats found. Play some games first!");
            return;
        }

        List<PlayerScore> scores = new ArrayList<>();

        for (File file : files) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String playerName = reader.readLine().split(": ")[1];
                int deciphered = 0;
                int attempted = 0;

                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.startsWith("Codes Deciphered:")) {
                        deciphered = Integer.parseInt(line.split(": ")[1]);
                    } else if (line.startsWith("Codes Attempted:")) {
                        attempted = Integer.parseInt(line.split(": ")[1]);
                    }
                }

                if (attempted > 0) {
                    scores.add(new PlayerScore(playerName, deciphered, attempted));
                }
            } catch (IOException | NumberFormatException | NullPointerException e) {
                System.out.println("Error reading stats from: " + file.getName());
            }
        }

        if (scores.isEmpty()) {
            System.out.println("No valid stats to rank.");
            return;
        }

        scores.sort((a, b) -> Double.compare(b.successRate, a.successRate));

        System.out.println("\n=== Top 10 Players by Success Rate ===");
        for (int i = 0; i < 10; i++) {
            if (i < scores.size()) {
                PlayerScore s = scores.get(i);
                System.out.printf("%d. %s - %d/%d (%.2f%%)\n", i + 1, s.name, s.deciphered, s.attempted, s.successRate * 100);
            } else {
                System.out.printf("%d. ---\n", i + 1);
            }
        }
        System.out.println("======================================\n");

    }
}