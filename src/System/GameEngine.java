package System;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class GameEngine {

    private final Interface userInterface;
    private Rounds rounds;

    public GameEngine() {
        this.userInterface = new Interface();
        this.rounds = new Rounds();
    }

    public void start() {
        userInterface.welcomeMessage();
        gameMode();
        rounds.playGame();
        playAgain();
    }

    private void gameMode() {
        int choice = userInterface.getChoice();
        Levels levels = Levels.Choices(choice);

        System.out.print("Great! you have selected " + levels.name() + " mode\n");
        System.out.print("You have " + levels.maxGuesses + " chances\n");

        getWords(choice);
    }

    private void getWords(int choice) {
        try {
            Path filePath = null;

            if (choice == 1) {
                filePath = Path.of("EASY");
            } else if (choice == 2) {
                filePath = Path.of("MEDIUM");
            } else if (choice == 3) {
                filePath = Path.of("HARD");
            }

            assert filePath != null;
            List<String> lines = Files.readAllLines(filePath);
            rounds.getWord(lines);
        }catch (IOException e) {
            System.out.println("Something went wrong");
        }
    }

    private void playAgain(){
        String response;

        do {
            System.out.print("Do you want to play again? (Y/N): ");
            response = Interface.scanner.next().toUpperCase();

            if (!response.equals("Y") && !response.equals("N")){
                System.out.println("Incorrect choice");
            } else if (response.equals("Y")) {
                rounds = new Rounds();
                gameMode();
                rounds.playGame();
            } else {
                System.out.print("GoodBye....");
            }
        }while (!response.equals("N"));
    }

}
