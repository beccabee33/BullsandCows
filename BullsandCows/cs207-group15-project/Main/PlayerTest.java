import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.Scanner;

import org.junit.Test;

public class PlayerTest {

    Player player = new Player("player");

    @Test
    public void testAddBulls() {
        System.setIn(new ByteArrayInputStream("2\n".getBytes()));
        Scanner scanner = new Scanner(System.in);
        int inputbulls = scanner.nextInt();

        player.addBulls(inputbulls);
        assertEquals(2, player.getBulls());

        System.setIn(new ByteArrayInputStream("2\n".getBytes()));
        scanner = new Scanner(System.in);
        inputbulls = scanner.nextInt();

        player.addBulls(inputbulls);
        assertEquals(4, player.getBulls());
        
        scanner.close();
    }

    @Test
    public void testAddCows() {
        System.setIn(new ByteArrayInputStream("4\n".getBytes()));
        Scanner scanner = new Scanner(System.in);
        int inputcows = scanner.nextInt();

        player.addCows(inputcows);
        assertEquals(4, player.getCows());

        System.setIn(new ByteArrayInputStream("2\n".getBytes()));
        scanner = new Scanner(System.in);
        inputcows = scanner.nextInt();

        player.addCows(inputcows);
        assertEquals(6, player.getCows());

        scanner.close();
    }

    @Test
    public void testAddGuess() {
        System.setIn(new ByteArrayInputStream("\n".getBytes()));

        player.addGuess();
        assertEquals(1, player.getGuess());

        player.addGuess();
        assertEquals(2, player.getGuess());
    }

    @Test
    public void testGetName() {
        assertEquals("player", player.getName());
    }

    @Test
    public void testIncrementAttempted() {
        System.setIn(new ByteArrayInputStream("\n\n".getBytes()));

        player.incrementAttempted();
        assertEquals(1, player.getAttempted());

        player.incrementAttempted();
        assertEquals(2, player.getAttempted());
    }

    @Test
    public void testIncrementDeciphered() {
        System.setIn(new ByteArrayInputStream("\n\n".getBytes()));

        player.incrementDeciphered();
        assertEquals(1, player.getDeciphered());

        player.incrementDeciphered();
        assertEquals(2, player.getDeciphered());
    }

    @Test
    public void testSaveStats() {
        player.saveStats();

        String filepath = ("Resources/" + player.getName() + "_stats.txt");
        File file = new File(filepath);

        assertTrue(file.exists());
    }
}
