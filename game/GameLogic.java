package game;

import game.Enumerators.*;
import static game.Enumerators.ItemType.*;

import static game.Enumerators.RollType.*;
import static game.Display.*;
import static game.InventoryManager.*;
import static game.DataLoader.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static game.PlayerStats.*;
import static game.InteractionManager.*;

public class GameLogic {
    static final int monsterMaxHealth = 5;

    static int monsterCurrentHealth = monsterMaxHealth;

    static boolean gameOver = false;
    static int roll = 0;

    static State currentState = State.GAME_START;

    static void gameStart() throws InterruptedException, IOException {
        if (coins > 0) {
            System.out.println("\nFinal bounty: " + coins + " coins.\n");
            INSTRUCTION = "\nWant to play again? y/n";
        } else {
            INSTRUCTION = "\nReady to play? y/n";
        }
        coins = 0;
        playerInput = playerChoice(Display::printTitle, "y", "n");
        if (playerInput.equals("y"))
            currentState = State.LOBBY;
        else
            currentState = State.QUIT;
    }

    static void lobby() throws InterruptedException, IOException {
        INSTRUCTION = "\n\nDo you want to visit the (s)hop, go to the (d)ungeon, or (q)uit the game?";
        playerInput = playerChoice(Display::printLobby, "s", "d", "q");
        if (playerInput.equals("s"))
            currentState = State.SHOP;
        else if (playerInput.equals("d"))
            currentState = State.DOOR;
        else
            currentState = State.QUIT;
    }

    static void gameOver() throws InterruptedException {
        playerCurrentHealth = playerMaxHealth;
        int potentialScore = coins;
        System.out.print("\nYour potential bounty: " + potentialScore + " coins.\n");
        coins = 0;
        System.out.print("\nYour actual bounty: " + coins + ".\n");
        Thread.sleep(LONGSLEEP);
        currentState = State.GAME_START;
    }

    static void door() throws InterruptedException, IOException {
        INSTRUCTION = "\nYou approach a (d)oor. Do you enter or (q)uit the dungeon?\nPress 'i' to view inventory";
        playerInput = playerChoice(Display::printDoor, "d", "q", "i");
        switch (playerInput) {
        case "d":
            animateDoor();
            System.out.println("\nThe door creaks as you open it...\n");
            Thread.sleep(SLEEP);
            if (DOOR.roll() == DOOR.max - 1)
                currentState = State.RIDDLECAT;
            else if (DOOR.roll() >= (DOOR.max / 2) - 3)
                currentState = State.MONSTER;
            else
                currentState = State.TREASURE;
            break;
        case "q":
            if (coins > 0)
                System.out.println("\nYou leave the dungeon with your spoils.\n ");
            else {
                System.out.println("\nPerhaps you're not built to be an adventurer. You leave empty-handed.\n");
            }
            Thread.sleep(SLEEP);
            currentState = State.LOBBY;
            break;
        case "i":
            currentState = State.INVENTORY;
            break;
        default:
            throw new IllegalArgumentException();
        }
    }

    static void riddleCat() throws InterruptedException, IOException {
        System.out.println("This is a strange ro-");
        Thread.sleep(SLEEP);
        clearScreen();
        printRiddleCat();
        System.out.println("\nPurrrrhaps you seek passage, adventurer. Solve my cat-undrum and I shall let you pass.\n");
        System.out.println("Fail and I shall eat you. Yum.\n");
        Thread.sleep(SLEEP + 3000);

        roll = (int) (Math.random() * (riddleList.size() - 1)) + 1;
        String correctAnswer = correctAnswers.get(roll).toLowerCase().trim();
        for (int i = 0; i < 3; i++) {
            System.out.println("Number of tries left: " + (3 - i));
            playerInput = riddleChoice(correctAnswer, roll, Display::printRiddleCat);
            if (playerInput.toLowerCase().equals(correctAnswer)) {
                System.out.println("\nYou're smarter than you look. Take this key... \noh, and these shiny things.\n");
                Thread.sleep(SLEEP + SLEEP);
                System.out.println("WOW! The cat generously gives you 1000 coins.\n");
                coins += 1000;
                Thread.sleep(SLEEP + SLEEP);
                break;
            }
            if (i == 2) {
                System.out.println("Nice try! I'm not actually going to eat you, get out of here before I change my meowined.");
                Thread.sleep(SLEEP + 1500);
            }
        }
        currentState = State.DOOR;
    }

    static void monster() throws InterruptedException, IOException {
        monsterCurrentHealth = monsterMaxHealth;
        System.out.println("\nThere is a monster on the other side of the door!\n");
        INSTRUCTION = "\nDo you wish to (f)ight it, or (r)un?\n";
        playerInput = playerChoice(Display::printMonster, "f", "r");
        if (playerInput == "r") {
            System.out.println("\nYou leave with haste!\n");
            Thread.sleep(SLEEP);
            currentState = State.DOOR;
        } else {
            boolean win = fight();
            if (win)
                currentState = State.PLAYERWINS;
            else
                currentState = State.MONSTERWINS;
        }
    }

    static void treasure() throws InterruptedException, IOException {
        printTreasure();
        int treasureAmount = TREASURE.roll();
        coins += treasureAmount;
        System.out.println("\nYou find " + treasureAmount + " coins!\n");
        Thread.sleep(SLEEP + SLEEP);
        currentState = State.DOOR;
    }

    static void playerWins() throws InterruptedException, IOException {
        System.out.println("\nThe monster squeals in pain.\nYou watch him fall limp to the ground.\n");
        Thread.sleep(SLEEP);
        System.out.println("\nYou search the room...\n");
        Thread.sleep(SLEEP);
        int lootAmount = (int) (Math.random() * 250) + 1;
        System.out.println("\nYou find " + lootAmount + " coins worth of treasure.\n");
        coins += lootAmount;
        Thread.sleep(SLEEP);
        lootCheck();
        System.out.println("\nYou continue through the dungeon...\n");
        Thread.sleep(SLEEP);
        currentState = State.DOOR;
    }

    static void monsterWins() throws InterruptedException, IOException {
        System.out.println("\nYou crumple to the floor.\nThis is the end of your journey.\n");
        Thread.sleep(SLEEP + SLEEP);
        currentState = State.GAME_OVER;
    }

    static void quit() throws InterruptedException {
        clearScreen();
        System.out.println("\nThanks for playing!\n");
        gameOver = true;
    }

    static void shop() throws InterruptedException, IOException {
        INSTRUCTION = "\n\nDo you want to (p)urchase something, (s)ell something or go (b)ack?";
        playerInput = playerChoice(Display::printShop, "p", "s", "b");
        if (playerInput.equals("p"))
            currentState = State.BUY;
        else if (playerInput.equals("s"))
            currentState = State.SELL;
        else
            currentState = State.LOBBY;
    }

    static void buy() throws InterruptedException, IOException {
        printBuyInterface();
    }

    static void sell() throws InterruptedException, IOException {
        INSTRUCTION = "Down list: S | Up list: W | Type (sell) to sell | Or go (b)ack";
        playerInput = playerChoice(Display::printSellInterface, "b", "w", "s", "sell");
        if (playerInput.equals("b")) {
            currentState = State.SHOP;
        } else if (playerInput.equals("s")) {
            if (selectionTracker == itemsToSell.size() - 1)
                selectionTracker = 0;
            else
                selectionTracker += 1;
        } else if (playerInput.equals("w")) {
            if (selectionTracker == 0)
                selectionTracker = itemsToSell.size() - 1;
            else
                selectionTracker -= 1;
        } else if (playerInput.equals("sell")) {
            if (!itemsToSell.isEmpty()) {
                removeItem(selectedItem);
                coins += selectedItem.price;
                selectedItem = null;
                selectionTracker = Math.max(selectionTracker - 1, 0);
            }
        }
    }

    static void inventory() throws InterruptedException, IOException {
        INSTRUCTION = "";
        playerInput = playerChoice(Display::printInventory, "b", "p");
        WARNING = "";
        if (playerInput.equals("b"))
            currentState = State.DOOR;
        if (playerInput.equals("p")) {
            if (playerInventory.containsKey(Item.HEALTH_POTION)) {
                playerCurrentHealth = Math.min(playerCurrentHealth + 4, playerMaxHealth);
                removeItem(Item.HEALTH_POTION);
            } else if (playerMaxHealth - playerCurrentHealth != 0)
                WARNING += "You're already at full HP!\n";
        }
    }

    static boolean fight() throws InterruptedException {
        while (true) {
            System.out.println("\nYou swing your sword...\n");
            int playerAttack = playerAttackDamage;
            roll = PLAYERDAMAGE.roll();
            if (roll > 0)
                playerAttack += roll;
            else
                playerAttack = 0;
            if (hasItem(ItemType.SWORD) && playerAttack != 0)
                playerAttack += inventoryGet(ItemType.SWORD).value;
            monsterCurrentHealth -= playerAttack;
            Thread.sleep(SLEEP);
            System.out.println("\nYou deal " + playerAttack + " damage to the monster.\n");
            if (hasItem(ItemType.SWORD) && playerAttack > 0)
                System.out.println("Your " + inventoryGet(SWORD).itemName + " adds " + inventoryGet(SWORD).value + " damage.\n");
            Thread.sleep(SLEEP);
            System.out.println("\nThe monster has " + Math.max(monsterCurrentHealth, 0) + " HP remaining.\n");
            Thread.sleep(SLEEP);

            if (monsterCurrentHealth <= 0)
                break;

            System.out.println("\nThe monster takes a swipe with his claws at you...\n");
            int monsterAttackDamage = MONSTERDAMAGE.roll();
            Thread.sleep(SLEEP);
            if (hasItem(ItemType.ARMOUR) && monsterAttackDamage != 0) {
                System.out.println("\nYour " + inventoryGet(ARMOUR).itemName + " reduces damage taken by " + inventoryGet(ARMOUR).value + " damage.\n");
                monsterAttackDamage = Math.max(0, monsterAttackDamage - inventoryGet(ARMOUR).value);
                Thread.sleep(SLEEP);
            }
            playerCurrentHealth -= monsterAttackDamage;
            System.out.println("\nIt deals " + monsterAttackDamage + " damage to you!\n");
            Thread.sleep(SLEEP);
            System.out.println("\nYou have " + Math.max(playerCurrentHealth, 0) + " HP remaining.\n");
            Thread.sleep(SLEEP);
            if (playerCurrentHealth <= 0)
                break;
        }
        if (monsterCurrentHealth <= 0)
            return true;
        else
            return false;
    }

    static void lootCheck() throws InterruptedException {
        if (LOOTCHECK.roll() >= 7) {
            Item foundItem;
            List<Item> possibleItems = new ArrayList<>();
            System.out.println("\nYou notice something in the corner of the room...\n");
            Thread.sleep(SLEEP);
            if (LOOTCHECK.roll() == 10) {
                for (Item item : Item.values()) {
                    if (item.rarity == Rarity.EPIC) {
                        possibleItems.add(item);
                    }
                }
            } else if (LOOTCHECK.roll() >= 8) {
                for (Item item : Item.values()) {
                    if (item.rarity == Rarity.RARE) {
                        possibleItems.add(item);
                    }
                }
            } else {
                for (Item item : Item.values()) {
                    if (item.rarity == Rarity.COMMON) {
                        possibleItems.add(item);
                    }
                }
            }
            roll = (int) (Math.random() * possibleItems.size());
            foundItem = possibleItems.get(roll);
            System.out.println("\nIt's a " + foundItem.rarity.toString().toLowerCase() + " " + foundItem.itemName + ".\n");
            addItem(foundItem);
            Thread.sleep(SLEEP);
            if (foundItem.type != ItemType.POTION) {
                Item equippedItem = equippedItems.get(foundItem.type);
                if (equippedItem == null || foundItem.value > equippedItem.value) {
                    equipItem(foundItem);
                    System.out.println("\nYou equip the " + foundItem.itemName + ".\n");
                    Thread.sleep(SLEEP);
                }
            }
        }
    }

}