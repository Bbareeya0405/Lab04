public class Lab05 {
    public static void main(String[] args) {
        System.out.println("=== INITIALIZING CHARACTERS & ACCESSORIES ===");
        RPGCharacter alice = new Warrior("Alice", 2, 10.0);
        RPGCharacter bob = new Mage("Bob", 2, 10.0);

        Accessory ironSword = new Sword("Iron Sword", 20.0, 1);
        Accessory steelSword = new Sword("Steel Sword", 35.0, 1);
        Accessory woodenShield = new Shield("Wooden Shield", 10.0, 1);
        Accessory swiftBoots = new Boots("Swift Boots", 0.15, 1);

        alice.showStatus();
        bob.showStatus();

        System.out.println("\n=== EQUIPPING ACCESSORIES ===");
        alice.equipAccessory(ironSword);
        alice.equipAccessory(steelSword); // ทดสอบใส่ดาบซ้ำ -> จะถอด Iron Sword ออกอัตโนมัติ
        alice.equipAccessory(swiftBoots);

        bob.equipAccessory(woodenShield);

        alice.showStatus();
        bob.showStatus();

        System.out.println("\n=== BATTLE INTERACTION ===");
        alice.attack(bob);
        System.out.println();
        bob.attack(alice);

        System.out.println("\n=== LEVEL UP & FINAL STATUS ===");
        alice.levelUp();
        alice.showStatus();
        bob.showStatus();
    }
}
