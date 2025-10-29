import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        try{
            Game.startGame();
        } catch (IOException e) {
            System.out.println("Error: IO Exception");
        }
        
    }
}