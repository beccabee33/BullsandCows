import static org.junit.Assert.assertTrue;

import java.io.*;
import org.junit.Test;

import junit.framework.Assert;

public class GameTest {
    @Test
    public void testPlayGame() {
        Player player = new Player("testPlayer");
        String input = "5734\n";  // Guess the correct code immediately
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Game.playGame("5734", player);  // Simulate correct code

        String output = out.toString();
        Assert.assertTrue(output.contains("Bulls: 4"));
        Assert.assertTrue(output.contains("Codes deciphered: 1"));
    }

    @Test
    public void testStartGame() {
        String input = "Skye\nno\nno\nnew\nnumber\n5734\n5734\n";  // Player name, no stats/leaderboard, choose new/number, correct guess
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        try {
            Game.startGame();
        } catch (Exception ignored) {}

        String output = out.toString();
        Assert.assertTrue(output.contains("Generated secret code"));
        Assert.assertTrue(output.contains("Player Stats"));
    }

    @Test
    public void testShowSolutionCommand() {
        Player player = new Player("admin");
        String input = "1234\nshow\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Game.playGame("5678", player);

        String output = out.toString();
        Assert.assertTrue(output.contains("The secret code is: 5678"));
        Assert.assertTrue(output.contains("Game over."));
    }

    @Test
    public void testInvalidGuessLength() {
        Player player = new Player("admin");
        String input = "12\n12345\nabcd\nexit\n"; // Invalid lengths then exit
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Game.playGame("abcd", player);

        String output = out.toString();
        Assert.assertTrue(output.contains("Invalid length of guess"));
    }

    @Test
    public void testSaveCodeOnExit() {
        Player player = new Player("Skye");
        String input = "1234\nexit\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Game.playGame("1234", player);

        String output = out.toString();
        Assert.assertTrue(output.contains("Code has been saved!"));
    }

    @Test
    public void testDisplayStatsFromFile() {
        Player player = new Player("StatTest");
        player.incrementDeciphered();
        player.incrementAttempted();
        player.addBulls(4);
        player.addCows(2);
        player.addGuess();
        player.saveStats();

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Player.displayStatsFromFile("StatTest");

        String output = out.toString();
        assertTrue(output.contains("Player: StatTest"));
        assertTrue(output.contains("Codes Deciphered: 1"));
    }

    @Test
    public void testLeaderboard() {
        // Make sure a player has stats
        Player p = new Player("LeaderboardTest");
        p.incrementDeciphered();
        p.incrementAttempted();
        p.saveStats();

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Game.showLeaderboard();

        String output = out.toString();
        assertTrue(output.contains("Top 10 Players by Success Rate"));
        assertTrue(output.contains("LeaderboardTest"));
    }
}