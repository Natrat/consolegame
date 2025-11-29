package game;

import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

import static game.Display.*;
import static game.DataLoader.*;

public class InteractionManager {
    static final Scanner SCANNER = new Scanner(System.in);
    static String playerInput = "";

    static String playerChoice(Printer printer, String... inputChoices) throws IOException, InterruptedException {
        while (true) {
            printer.print();
            System.out.println(INSTRUCTION);
            System.out.print("\n\nInput your command: ");
            String playerInput = SCANNER.nextLine().toLowerCase();
            System.out.println();
            for (String choice : inputChoices) {
                if (playerInput.equals(choice)) {
                    return choice;
                } else {
                    clearScreen();
                    System.out.println("[ Incorrect input, try again ]");
                }
            }
        }
    }

    static String riddleChoice(String answer, int index, Printer printer) throws IOException, InterruptedException {
        while (true) {
            printer.print();
            for (String line : riddleList.get(index))
                System.out.println(line);
            for (int i = 1; i < riddleList.get(index).length + 1; i++) {
                System.out.println("\n" + i + ". " + Character.toUpperCase(answerList.get(index)[i - 1].charAt(0)) + answerList.get(index)[i - 1].substring((1)) + ".");
            }
            System.out.print("\n\nInput your command (the word not number): ");
            String playerInput = SCANNER.nextLine().toLowerCase().trim();
            System.out.println();
            if (playerInput.equals(answer.trim()))
                return playerInput;
            else if (Arrays.asList(answerList.get(index)).contains(playerInput)) {
                return "wrong";
            } else {
                clearScreen();
                System.out.println("[ Incorrect input, try again ]");
            }
        }
    }
}
