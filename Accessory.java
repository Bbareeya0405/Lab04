public interface Accessory {
    String getName();
    int getLevel();
    void levelUp();
    double getRunSpeedModifier(double baseRunSpeed);
    double getAttackBonus();
    double getDefenseBonus();
}

abstract class BaseAccessory implements Accessory {
    protected String name;
    protected int level;

    public BaseAccessory(String name, int level) {
        this.name = name;
        this.level = Math.max(1, level);
    }

    @Override public String getName() { return name; }
    @Override public int getLevel() { return level; }
    @Override public void levelUp() { this.level++; }
    @Override public double getRunSpeedModifier(double baseRunSpeed) { return 0.0; }
    @Override public double getAttackBonus() { return 0.0; }
    @Override public double getDefenseBonus() { return 0.0; }
}

class Sword extends BaseAccessory {
    private final double baseDamage;

    public Sword(String name, double baseDamage, int level) {
        super(name, level);
        this.baseDamage = baseDamage;
    }

    @Override
    public double getAttackBonus() {
        return baseDamage * (1.0 + 0.1 * level);
    }

    @Override
    public double getRunSpeedModifier(double baseRunSpeed) {
        return -baseRunSpeed * (0.1 + 0.04 * level);
    }
}

class Shield extends BaseAccessory {
    private final double baseDefense;

    public Shield(String name, double baseDefense, int level) {
        super(name, level);
        this.baseDefense = baseDefense;
    }

    @Override
    public double getDefenseBonus() {
        return baseDefense * (1.0 + 0.05 * level);
    }

    @Override
    public double getRunSpeedModifier(double baseRunSpeed) {
        return -baseRunSpeed * (0.1 + 0.08 * level);
    }
}

class Boots extends BaseAccessory {
    private final double speedBonusPercent;

    public Boots(String name, double speedBonusPercent, int level) {
        super(name, level);
        this.speedBonusPercent = speedBonusPercent;
    }

    @Override
    public double getRunSpeedModifier(double baseRunSpeed) {
        return baseRunSpeed * (speedBonusPercent * level);
    }
}
