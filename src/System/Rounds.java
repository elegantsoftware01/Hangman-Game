package System;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Rounds {

    private final HangmanArt hangmanArt;

    private final Random random = new Random();
    private final ArrayList<Character> wordState = new ArrayList<>();
    private String word;

    Rounds(){
        this.hangmanArt = new HangmanArt();
    }

    public void getWord(List<String> lines){
        word = lines.get(random.nextInt(lines.size()));

        for (int i = 0; i < word.length(); i++){
            wordState.add('_');
        }
    }

    public void playGame(){
        int attempts = 6;

        while (true){
            System.out.print("Word: ");

            for (char c : wordState){
                System.out.print(c + " ");
            }

            System.out.println();

            System.out.print("Letter: ");
            char guess = Interface.scanner.next().toLowerCase().charAt(0);

            if (wordState.contains(guess)){
                System.out.print("You have already entered \n" + guess);
                continue;
            }else {
                for (int i = 0; i < word.length(); i++){
                    if (word.charAt(i) == guess){
                        wordState.set(i, guess);
                    }
                }
            }

            if (word.indexOf(guess) >= 0){
                System.out.print(">>> Correct guess <<<\n");
                if (!wordState.contains('_')){
                    System.out.print("-----------\n");
                    System.out.print("  You win  \n");
                    System.out.print("-----------\n");
                    return;
                }
            }else {
                System.out.print(">>> Wrong guess <<<\n");
                attempts--;

                System.out.print("You have " + attempts + " attempts left\n");

                System.out.print(hangmanArt.createHangMan(attempts));

                if (attempts == 0){
                    System.out.print("------------\n");
                    System.out.print("  You lose  \n");
                    System.out.print("------------\n");

                    System.out.print(attempts + " attempts left!\n");
                    return;
                }

            }

        }

    }
}
