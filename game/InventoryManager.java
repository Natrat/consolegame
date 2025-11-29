package game;

import game.Enumerators.*;

import java.util.HashMap;

public class InventoryManager {
    static HashMap<Item, Integer> playerInventory = new HashMap<>();
    static HashMap<ItemType, Item> equippedItems = new HashMap<>();
    static int coins = 0;

    static boolean hasItem(ItemType requiredItem) {
        for (ItemType item : equippedItems.keySet()) {
            if (item == requiredItem) {
                return true;
            }
        }
        return false;
    }

    static void addItem(Item item) {
        int currentInInventory = playerInventory.getOrDefault(item, 0);
        int max;
        if (item.type == ItemType.POTION)
            max = 3;
        else
            max = 1;

        if (currentInInventory < max)
            playerInventory.put(item, currentInInventory += 1);
        else
            System.out.println("\nYou don't seem to have room to take this with you.\nYou leave it where you found it.\n");
    }

    static void removeItem(Item item) {
        int currentInInventory = playerInventory.getOrDefault(item, 0);

        if (currentInInventory == 1)
            playerInventory.remove(item);
        currentInInventory = playerInventory.getOrDefault(item, 0);
        if (currentInInventory >= 1)
            playerInventory.put(item, currentInInventory -= 1);
    }

    static void equipItem(Item item) {
        Item currentlyEquipped = equippedItems.getOrDefault(item.type, null);
        int oldCount = playerInventory.getOrDefault(item, 0);

        if ((currentlyEquipped == null || !currentlyEquipped.itemName.equals(item.itemName)) && oldCount > 0) {
            equippedItems.put(item.type, item);
            int newCount = oldCount - 1;
            if (newCount > 0)
                playerInventory.put(item, newCount);
            else
                playerInventory.remove(item);
        }
    }

    static Item inventoryGet(ItemType item) {
        return equippedItems.get(item);
    }

}
