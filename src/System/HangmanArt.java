package System;

public class HangmanArt {

    public String createHangMan(int wrongGuess){
        return switch (wrongGuess){
            case 5 -> """
                      
                       O
                      
                      """;
            case 4 -> """
                    \s
                       O
                       |
                     \s
                    \s""";
            case 3 -> """
                    \s
                       O
                      /|
                     \s
                    \s""";
            case 2 -> """
                    \s
                       O
                      /|\\
                     \s
                    \s""";
            case 1 -> """
                     
                       O
                      /|\\
                      /
                     """;
            case 0 -> """
                     
                       O
                      /|\\
                      / \\
                     """;
            default -> "";
        };
    }
}
