package game;

import static game.GameLogic.*;
import static game.InteractionManager.SCANNER;
import static game.DataLoader.*;
import static game.Display.clearScreen;
import static game.InventoryManager.*;

import java.io.IOException;

import game.Enumerators.Item;

public class DungeonGame {
    public static void main(String[] args) throws InterruptedException, IOException {
        clearScreen();
        populateLists();

        while (!gameOver) {
            switch (currentState) {
            case LOBBY:
                clearScreen();
                lobby();
                break;
            case GAME_START:
                addItem(Item.BRONZE_ARMOUR);
                clearScreen();
                gameStart();
                break;
            case DOOR:
                clearScreen();
                door();
                break;
            case MONSTER:
                clearScreen();
                monster();
                break;
            case TREASURE:
                clearScreen();
                treasure();
                break;
            case RIDDLECAT:
                clearScreen();
                riddleCat();
                break;
            case PLAYERWINS:
                clearScreen();
                playerWins();
                break;
            case MONSTERWINS:
                clearScreen();
                monsterWins();
                break;
            case GAME_OVER:
                clearScreen();
                gameOver();
                break;
            case INVENTORY:
                clearScreen();
                inventory();
                break;
            case SHOP:
                clearScreen();
                shop();
                break;
            case BUY:
                clearScreen();
                buy();
                break;
            case SELL:
                clearScreen();
                sell();
                break;
            case QUIT:
                clearScreen();
                quit();
                break;
            default:
                System.out.println("Invalid state detected");
                gameOver = true;
                break;
            }
        }
        SCANNER.close();
    }
}