// Abstract base class
public abstract class CrewMember {
    private String name;
    private int hp;
    private String role;

    public CrewMember(String name, int hp, String role) {
        this.name = name;
        this.hp = hp;
        this.role = role;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public String getRole() {
        return role;
    }

    // Concrete method
    public void recharge() {
        System.out.println(getName() + " is recharging energy...");
    }

    // Abstract methods
    public abstract void useAbility();
    public abstract void describeRole();
}

// Interfaces
interface Repairable {
    void repairShip(int amount);
}

interface Boostable {
    void activateBoost();
}

// Subclass: Pilot
class Pilot extends CrewMember implements Boostable {
    private int shipSpeed;

    public Pilot(String name, int hp, int shipSpeed) {
        super(name, hp, "Pilot");
        this.shipSpeed = shipSpeed;
    }

    @Override
    public void useAbility() {
        System.out.println(getName() + " maneuvers the ship at speed " + shipSpeed + "!");
    }

    @Override
    public void describeRole() {
        System.out.println(getName() + " is the Pilot, responsible for navigation.");
    }

    @Override
    public void activateBoost() {
        System.out.println(getName() + " activates speed boost!");
    }
}

// Subclass: Gunner
class Gunner extends CrewMember {
    private String weaponType;
    private int ammo;

    public Gunner(String name, int hp, String weaponType, int ammo) {
        super(name, hp, "Gunner");
        this.weaponType = weaponType;
        this.ammo = ammo;
    }

    @Override
    public void useAbility() {
        if (ammo > 0) {
            System.out.println(getName() + " fires " + weaponType + "! Ammo left: " + (--ammo));
        } else {
            System.out.println(getName() + " is out of ammo!");
        }
    }

    @Override
    public void describeRole() {
        System.out.println(getName() + " is the Gunner, handling weapons.");
    }
}

// Subclass: Engineer
class Engineer extends CrewMember implements Repairable {
    private int repairSkill;

    public Engineer(String name, int hp, int repairSkill) {
        super(name, hp, "Engineer");
        this.repairSkill = repairSkill;
    }

    @Override
    public void useAbility() {
        System.out.println(getName() + " uses repair skill level " + repairSkill + "!");
    }

    @Override
    public void describeRole() {
        System.out.println(getName() + " is the Engineer, maintaining the ship.");
    }

    @Override
    public void repairShip(int amount) {
        System.out.println(getName() + " repairs the ship by " + amount + " points!");
    }
}
