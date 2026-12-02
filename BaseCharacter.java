

import java.util.ArrayList;
import java.util.List;

public abstract class BaseCharacter implements RPGCharacter {
    protected final String name;
    protected int level;
    protected final double baseRunSpeed;
    protected double currentHp;
    protected double currentMana;
    protected List<Accessory> accessories;

    public BaseCharacter(String name, int level, double baseRunSpeed) {
        this.name = name;
        this.level = Math.max(1, level);
        this.baseRunSpeed = baseRunSpeed;
        this.accessories = new ArrayList<>();
        this.currentHp = getMaxHp();
        this.currentMana = getMaxMana();
    }

    public abstract double getMaxHp();
    public abstract double getMaxMana();

    public double getMaxRunSpeed() {
        return baseRunSpeed * (0.1 + 0.03 * level);
    }

    @Override
    public double getRunSpeed() {
        double speed = getMaxRunSpeed();
        for (Accessory item : accessories) {
            speed += item.getRunSpeedModifier(baseRunSpeed);
        }
        return Math.max(0.0, speed);
    }

    @Override
    public void levelUp() {
        double oldMaxHp = getMaxHp();
        this.level++;
        double newMaxHp = getMaxHp();
        this.currentHp = Math.min(newMaxHp, this.currentHp + (newMaxHp - oldMaxHp));
        this.currentMana = getMaxMana();
        System.out.println(name + " leveled up to Lv." + level + "!");
    }

    @Override
    public void equipAccessory(Accessory item) {
        // ป้องกันใส่ของประเภทซ้ำ (เช่น ใส่ดาบ 2 เล่มพร้อมกัน)
        Accessory existingItem = null;
        for (Accessory acc : accessories) {
            if (acc.getClass() == item.getClass()) {
                existingItem = acc;
                break;
            }
        }
        if (existingItem != null) {
            unequipAccessory(existingItem);
        }

        accessories.add(item);
        System.out.println(name + " equipped " + item.getName() + " (Lv." + item.getLevel() + ")");
    }

    @Override
    public void unequipAccessory(Accessory item) {
        if (accessories.remove(item)) {
            System.out.println(name + " unequipped " + item.getName());
        }
    }

    protected double getTotalAttackBonus() {
        double total = 0;
        for (Accessory item : accessories) {
            total += item.getAttackBonus();
        }
        return total;
    }

    protected double getTotalDefenseBonus() {
        double total = 0;
        for (Accessory item : accessories) {
            total += item.getDefenseBonus();
        }
        return total;
    }

    @Override
    public void receiveDamage(double incomingDamage) {
        double defense = getTotalDefenseBonus();
        double finalDamage = Math.max(0.0, incomingDamage - defense);
        this.currentHp = Math.max(0.0, this.currentHp - finalDamage);
        System.out.printf(" -> %s takes %.1f damage (Blocked %.1f) | Remaining HP: %.1f/%.1f%n",
                name, finalDamage, defense, currentHp, getMaxHp());
    }

    @Override
    public void showStatus() {
        System.out.printf("[%s - %s] Lv.%d | HP: %.1f/%.1f | Mana: %.1f/%.1f | Speed: %.2f%n",
                this.getClass().getSimpleName(), name, level, currentHp, getMaxHp(), currentMana, getMaxMana(), getRunSpeed());
    }

    @Override public String getName() { return name; }
    @Override public int getLevel() { return level; }
    @Override public double getCurrentHp() { return currentHp; }
    @Override public double getCurrentMana() { return currentMana; }
}

class Warrior extends BaseCharacter {
    public Warrior(String name, int level, double baseRunSpeed) {
        super(name, level, baseRunSpeed);
    }

    @Override public double getMaxHp() { return 120.0 + 15.0 * level; }
    @Override public double getMaxMana() { return 30.0 + 2.0 * level; }

    @Override
    public void attack(RPGCharacter target) {
        double totalDamage = (10.0 * level) + getTotalAttackBonus();
        System.out.printf("%s slashes %s with physical attack (Raw Damage: %.1f)!%n", name, target.getName(), totalDamage);
        target.receiveDamage(totalDamage);
    }
}

class Mage extends BaseCharacter {
    public Mage(String name, int level, double baseRunSpeed) {
        super(name, level, baseRunSpeed);
    }

    @Override public double getMaxHp() { return 80.0 + 8.0 * level; }
    @Override public double getMaxMana() { return 100.0 + 10.0 * level; }

    @Override
    public void attack(RPGCharacter target) {
        double manaCost = 15.0;
        if (currentMana >= manaCost) {
            currentMana -= manaCost;
            double magicDamage = (15.0 * level) + (getTotalAttackBonus() * 1.2);
            System.out.printf("%s casts Fireball at %s (Raw Damage: %.1f | Mana left: %.1f)!%n",
                    name, target.getName(), magicDamage, currentMana);
            target.receiveDamage(magicDamage);
        } else {
            System.out.println(name + " is out of mana and uses weak staff bonk (Damage: 5.0)!");
            target.receiveDamage(5.0);
        }
    }
}
