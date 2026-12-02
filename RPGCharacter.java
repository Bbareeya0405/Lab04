public interface RPGCharacter {
    String getName();
    int getLevel();
    double getCurrentHp();
    double getCurrentMana();
    double getRunSpeed();
    void levelUp();
    void equipAccessory(Accessory item);
    void unequipAccessory(Accessory item);
    void attack(RPGCharacter target);
    void receiveDamage(double incomingDamage);
    void showStatus();
}
