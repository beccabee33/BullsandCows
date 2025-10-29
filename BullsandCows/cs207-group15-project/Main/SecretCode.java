import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SecretCode {

    public static int generate_number() {
        int[] array = new int[8];
        int x = 0;
        while (x < 8) {
            int random_num = 1 + (int)(Math.random() * 9);
            boolean duplicate = false;
            for (int i = 0; i < x; i++) {
                if (array[i] == random_num) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                array[x] = random_num;
                x++;
            }
        }
        int num_code = 0;
        for (int i = 0; i < array.length; i++) {
            num_code = num_code * 10 + array[i];
        }
        return num_code;
    }

    public static String generate_string() throws IOException { //Hugos letter code
        //Reads words from file to array
        List<String> listOfWords = new ArrayList<>();

        try{
            BufferedReader bf = new BufferedReader(new FileReader("Resources/words.txt"));
            String line = bf.readLine();

            while (line != null){
                listOfWords.add(line);
                line = bf.readLine();
            }

            bf.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found, Exiting game...");
        }

        String[] words = listOfWords.toArray(new String[0]); //Stores words in an array from file
        int rndmIndex = (int)(Math.random()* words.length); //Generates random index from 0 to number of words
        return words[rndmIndex]; //Returns randomly selected word

    }

    public static void saveToFile(String content, String playername) {//Hugos code
        try {
            FileWriter myWriter = new FileWriter("Resources/" + playername + "_secretcode.txt");
            myWriter.write(content);
            myWriter.close();
            System.out.println("\nCode has been saved!");
        } catch (IOException e) {
            System.out.println("An error occurred, code couldn't been saved.");
            e.printStackTrace();
        }
    }

    public static void readToFile() {
        try {
            File myObj = new File("Resources/secretcode.txt");
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                System.out.println(data);
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred, couldn't find your code.");
            e.printStackTrace();
        }
    }

    public static String LoadFromFile() {
        File file = new File("Resources/secretcode.txt");
        String secretCode = " ";
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                secretCode = scanner.nextLine();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found");
            e.printStackTrace();
            return null;
        }
        return secretCode.toString();
    }
}