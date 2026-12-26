package System;

public enum Levels {

    EASY(6),
    MEDIUM(6),
    HARD(6);

    public final int maxGuesses;

    Levels(int maxGuesses){
        this.maxGuesses = maxGuesses;
    }

    public static Levels Choices(int choices){
        return switch (choices){
            case 1 -> EASY;
            case 2 -> MEDIUM;
            case 3 -> HARD;
            default -> throw new IllegalArgumentException("Looks like it's not time to receive a choice");
        };
    }
}
