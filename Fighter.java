/**
 * Fighter model class for Dice Battle Arena.
 * Encapsulates name, HP, and attack power.
 */
public class Fighter {
    private String name;
    private int hp;
    private int attackPower;

    public Fighter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    // Check if fighter is still alive
    public boolean isAlive() {
        return hp > 0;
    }

    @Override
    public String toString() {
        return name + " [HP: " + hp + ", ATK: " + attackPower + "]";
    }
}
