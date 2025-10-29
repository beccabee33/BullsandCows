import static org.junit.Assert.*;
import java.io.*;
import java.util.Scanner;
import org.junit.Test;

public class SecretCodeTest {

    private final String resources = "Resources/secretcode.txt";

    @Test
    public void testLoadFromFile() throws IOException {
        new File("Resources").mkdirs();
        String expected = "testcode123";
        FileWriter writer = new FileWriter(resources);
        writer.write(expected);
        writer.close();

        String code = SecretCode.LoadFromFile();
        assertNotNull(code);
        assertEquals(expected, code);
    }

    @Test
    public void testGenerate_number() {
        int code = SecretCode.generate_number();
        String str = String.valueOf(code);

        assertEquals(8, str.length());
        assertEquals(8, str.chars().distinct().count());
        for (char c : str.toCharArray()) {
            assertTrue(Character.isDigit(c));
            assertTrue(c != '0');
        }
    }

        @Test
        public void testGenerate_string () throws IOException {
            new File("Resources").mkdirs();
            FileWriter writer = new FileWriter("Resources/words.txt");
            writer.write("code\nword\ntest\n");
            writer.close();

            String result = SecretCode.generate_string();
            assertNotNull(result);
            assertTrue(result.matches("[a-zA-Z]+"));
        }

        @Test
        public void testReadToFile () throws IOException {
            new File("Resources").mkdirs();
            FileWriter writer = new FileWriter(resources);
            writer.write("mocksecret");
            writer.close();

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            PrintStream originalOut = System.out;
            System.setOut(new PrintStream(out));

            SecretCode.readToFile();

            System.setOut(originalOut);
            assertTrue(out.toString().contains("mocksecret"));
        }

        @Test
        public void testSaveToFile () throws IOException {
            String content = "12345678";
            String name = "player";
            String filepath = "Resources/" + name + "_secretcode.txt";

            SecretCode.saveToFile(content, name);
            File file = new File(filepath);
            assertTrue(file.exists());

            Scanner reader = new Scanner(file);
            String saved = reader.nextLine();
            reader.close();
            assertEquals(content, saved);

            file.delete();
        }
}