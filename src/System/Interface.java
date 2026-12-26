package System;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Interface {

    public static Scanner scanner = new Scanner(System.in);

    public void welcomeMessage(){
        System.out.print("----------------------------\n");
        System.out.print("  Welcome to Java Hangman   \n");
        System.out.print("----------------------------\n");
    }

    public int getChoice(){
        while (true){
            System.out.print("Please select the difficulty level\n");
            System.out.print("1. Easy\n");
            System.out.print("2. Medium\n");
            System.out.print("3. Hard\n");
            System.out.print("Enter your choice (1-3): ");
            try {
                int input = scanner.nextInt();

                if (input >= 1 && input <= 3){
                    return input;
                }else {
                    System.out.println("Invalid choice, only 1-3");
                }
            }catch (InputMismatchException e){
                System.out.print("Only numbers, try again!\n");
                scanner.nextLine();
            }
        }
    }

}
