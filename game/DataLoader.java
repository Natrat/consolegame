package game;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DataLoader {
    static List<String[]> riddleList = new ArrayList<>();
    static List<String[]> answerList = new ArrayList<>();
    static List<String> correctAnswers = new ArrayList<>();

    static void populateLists() throws IOException {
        String[] array = { "", "", "", "" };
        String currentPath = "";
        List<List<String[]>> currentList = new ArrayList<>();
        currentList.add(riddleList);
        currentList.add(answerList);
        int arrayIndex = 0;
        for (int i = 0; i <= 1; i++) {
            if (i == 0) {
                currentPath = "riddlelist.txt";
            } else {
                currentPath = "riddleanswers.txt";
            }
            Path path = Path.of(currentPath);
            Scanner scanner = new Scanner(path);
            arrayIndex = 0;
            array = new String[] { "", "", "", "" };
            while (scanner.hasNext()) {
                String word = scanner.next().trim();
                if (word.equals("BREAK")) {
                    arrayIndex = 0;
                    continue;
                } else {
                    if (currentPath.equals("riddleanswers.txt"))
                        array[arrayIndex] += word;
                    else
                        array[arrayIndex] += word + " ";
                    if (word.substring(word.length() - 1).equals(".") || word.substring(word.length() - 1).equals("?")) {
                        if (arrayIndex == array.length - 1) {
                            if (currentPath.equals("riddleanswers.txt")) {
                                correctAnswers.add(word.toLowerCase().substring(0, word.length() - 1));
                            }
                            currentList.get(i).add(array);
                            array = new String[] { "", "", "", "" };
                            arrayIndex = 0;
                        } else
                            arrayIndex++;
                    }
                }
            }
            scanner.close();
        }
        for (int i = 0; i < answerList.size(); i++) {
            for (int x = 0; x <= 3; x++) {
                answerList.get(i)[x] = answerList.get(i)[x].toLowerCase().trim().substring(0, answerList.get(i)[x].length() - 1);
            }
        }
    }
    
}