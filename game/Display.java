package game;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import game.Enumerators.Item;
import static game.InventoryManager.*;
import static game.PlayerStats.*;

public class Display {
    static final String CLEAR = "\033[H\033[2J";
    static final int SLEEP = 1500;
    static final int LONGSLEEP = SLEEP * 3;
    static String INSTRUCTION = "";
    static String WARNING = "";

    static final String CENTER = "center";
    static final String CURSOR = " <--";
    static Item selectedItem;

    static int selectionTracker = 0;

    static List<Item> itemsToSell = new ArrayList<>();

    static void printRiddleCat() throws IOException {
        Path path = Path.of("riddlecat.txt");
        Scanner scanner = new Scanner(path);
        while (scanner.hasNextLine())
            System.out.println(scanner.nextLine());
        System.out.println();
        scanner.close();
    }

    static void printDoor(String doorType) throws IOException {
        Path path = Path.of(doorType);
        Scanner scanner = new Scanner(path);
        while (scanner.hasNextLine())
            System.out.println(scanner.nextLine());
        System.out.println();
        scanner.close();
    }

    static void printDoor() throws IOException {
        Path path = Path.of("door1.txt");
        Scanner scanner = new Scanner(path);
        while (scanner.hasNextLine())
            System.out.println(scanner.nextLine());
        System.out.println();
        scanner.close();
    }

    static void printTreasure() throws IOException {
        Path path = Path.of("treasure.txt");
        Scanner scanner = new Scanner(path);
        while (scanner.hasNextLine())
            System.out.println(scanner.nextLine());
        System.out.println();
        scanner.close();
    }

    static void printMonster() throws IOException {
        Path path = Path.of("dragon.txt");
        Scanner scanner = new Scanner(path);
        while (scanner.hasNextLine())
            System.out.println(scanner.nextLine());
        System.out.println();
        scanner.close();
    }

    static void animateDoor() throws InterruptedException, IOException {
        Path path = Path.of("door1.txt");
        for (int i = 1; i <= 5; i++) {
            clearScreen();
            path = Path.of("door" + String.valueOf(i) + ".txt");
            printDoor(path.toString());
            Thread.sleep(300);
        }
    }

    static void printTitle() throws InterruptedException, IOException {
        Path path = Path.of("title.txt");
        Scanner scanner = new Scanner(path);
        while (scanner.hasNextLine()) {
            System.out.println(scanner.nextLine());
        }
        scanner.close();
    }

    static void printInventory() {
        System.out.println("\n| Inventory: |");
        if (playerInventory.size() > 0) {
            for (Item item : playerInventory.keySet()) {
                String toDisplay;
                if (item == Item.HEALTH_POTION)
                    toDisplay = item.itemName + " - +" + item.value + "HP";
                else
                    toDisplay = item.itemName;
                System.out.println(toDisplay + " | Quantity: " + playerInventory.get(item));
            }
        } else
            System.out.println("--------");
        System.out.println("\n| Currently equipped: |");
        if (equippedItems.size() > 0) {
            for (Item item : equippedItems.values()) {
                System.out.println(item.itemName);
            }
        } else
            System.out.println("--------");
        System.out.println("\n\nCoins: " + coins + ".\n");
        System.out.println("\nHitpoints: " + playerCurrentHealth + "/" + playerMaxHealth + "HP\n\n");
        System.out.println("-----------------------------------------");
        System.out.println("\n\nPress (b) to go back\n");
        if (playerInventory.containsKey(Item.HEALTH_POTION))
            System.out.println("Press (p) to drink a health potion\n");
        System.out.println(WARNING);
    }

    static void printLobby() throws IOException {
        Path path = Path.of("lobby.txt");
        Scanner scanner = new Scanner(path);
        while (scanner.hasNextLine()) {
            System.out.println(scanner.nextLine());
        }
        scanner.close();
    }

    static void printShop() throws IOException {
        Path path = Path.of("shop.txt");
        Scanner scanner = new Scanner(path);
        while (scanner.hasNextLine()) {
            System.out.println(scanner.nextLine());
        }
        scanner.close();
    }

    static void printBuyInterface() throws IOException, InterruptedException {
        Path path = Path.of("shopinterface.txt");
        Scanner scanner = new Scanner(path);
        while (scanner.hasNextLine()) {
            System.out.println(scanner.nextLine());
        }
        scanner.close();
    }

    static void printSellInterface() throws InterruptedException, IOException {
        Path path = Path.of("shopinterface.txt");
        Scanner scanner = new Scanner(path);
        int numOfItems = 0;
        itemsToSell.clear();
        for (Item item : playerInventory.keySet()) { // This adds each invidual item to the itemsToSell list
            numOfItems = playerInventory.get(item);
            for (int i = 0; i < numOfItems; i++) {
                itemsToSell.add(item);
            }
        }
        int itemIndex = 0;
        int lineNumber = 0;
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String slotID = (itemIndex + 1) + "."; // 1. 2. 3. etc

            // If there are items to sell, print them using which index to place them at
            if (itemIndex < itemsToSell.size()) {
                if (line.contains(slotID)) {
                    Item item = itemsToSell.get(itemIndex);
                    line = replaceShopRow(line, item, slotID, itemIndex);
                    itemIndex++;
                }
            } else if (itemIndex == 0) {
                if (lineNumber == 1) {
                    line = replaceShopRow(line, "Your inventory is empty", CENTER);
                    itemIndex++;
                }
            }
            if (line.contains("Coins:")) { // Add number of coins to the line to print
                line = replaceShopRow(line, String.valueOf(coins), "Coins:");
            }
            if (line.contains("HP:")) {
                line = replaceShopRow(line, (String.valueOf(playerCurrentHealth) + "/" + String.valueOf(playerMaxHealth)), "HP:");
            }
            System.out.println(line); // Finally, print that line
            lineNumber++; // Increment the line number, keeps track of what line is currently about to print (treat lines as an arrayIndex, so 0 = 1)
        }
        scanner.close();
    }

    static String replaceShopRow(String toReplace, String item, String identifier) { // Print a string
        int startPosition;
        int marker;
        if (identifier.equals("center")) {
            startPosition = 1 + (toReplace.length() / 2) - (item.length()) + 1;
            marker = startPosition + (item.length() / 2) - 1;
        } else {
            startPosition = toReplace.indexOf(identifier);
            marker = startPosition + identifier.length() + 1;
        }
        return toReplace.substring(0, marker) + item.toString() + toReplace.substring(marker + item.toString().length(), toReplace.length());
    }

    static String replaceShopRow(String toReplace, Item item, String identifier, int index) { // Print data from an item
        int startPosition = toReplace.indexOf(identifier);
        int marker = startPosition + identifier.length() + 1;
        Item gameItem = (Item) item;
        String beforeMarker = toReplace.substring(0, marker);
        String afterMarker;

        if (selectionTracker == index)
            afterMarker = CURSOR + toReplace.substring(marker + gameItem.itemName.length() + CURSOR.length(), toReplace.length());
        else
            afterMarker = toReplace.substring(marker + gameItem.itemName.length(), toReplace.length());

        if (!itemsToSell.isEmpty())
            selectedItem = itemsToSell.get(selectionTracker);

        afterMarker = afterMarker + "   Price: " + gameItem.price + " coins";
        return beforeMarker + gameItem.itemName + afterMarker;
    }

    static void clearScreen() {
        try {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (Exception e) {
            // Fallback if something goes wrong
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }

    static void print(Printer toPrint) throws InterruptedException, IOException {
        toPrint.print();
    }

}
