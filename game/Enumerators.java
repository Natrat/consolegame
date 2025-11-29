package game;

public class Enumerators {
    enum State {
        GAME_START,
        DOOR,
        QUIT,
        TREASURE,
        MONSTER,
        RIDDLECAT,
        RUN,
        FIGHT,
        PLAYERWINS,
        MONSTERWINS,
        GAME_OVER,
        INVENTORY,
        SHOP,
        LOBBY,
        BUY,
        SELL
    }

    public enum RollType {
        DOOR(0, 15),
        TREASURE(100, 500),
        PLAYERDAMAGE(0, 3), 
        MONSTERDAMAGE(0, 3),
        LOOTCHECK(0, 10);

        public final int min;
        public final int max;

        RollType(int min, int max) {
            this.min = min;
            this.max = max;
        }

        public int roll() {
            int range = max - min + 1;
            int roll = (int) (Math.random() * range) + min;
            return roll;
        }
    }

    enum ItemType {
        POTION,
        SWORD,
        ARMOUR,
        NECKLACE,
        RING
    }

    enum Rarity {
        COMMON,
        RARE,
        EPIC
    }

    enum Item {
        BRONZE_SWORD(ItemType.SWORD, "Bronze shortsword", 1, 750, Rarity.COMMON),
        STEEL_SWORD(ItemType.SWORD, "Steel longsword", 2, 1500, Rarity.RARE),
        MITHRIL_SWORD(ItemType.SWORD, "Mithril sword", 3, 4000, Rarity.EPIC),
        HEALTH_POTION(ItemType.POTION, "Health potion", 4, 750, Rarity.COMMON),
        BRONZE_ARMOUR(ItemType.ARMOUR, "Bronze chainmail", 1, 1000, Rarity.COMMON),
        STEEL_ARMOUR(ItemType.ARMOUR, "Steel platemail", 2, 2500, Rarity.RARE),
        MAGIC_AMULET(ItemType.NECKLACE, "Amulet of Accuracy", 1, 5000, Rarity.EPIC),
        WARRIOR_RING(ItemType.RING, "Warrior's Ring", 1, 3000, Rarity.EPIC);

        public final ItemType type;
        public final String itemName;
        public final int value;
        public final int price;
        public final Rarity rarity;

        Item(ItemType type, String name, int value, int price, Rarity rarity) {
            this.type = type;
            this.itemName = name;
            this.value = value;
            this.price = price;
            this.rarity = rarity;
        }
    }
}
