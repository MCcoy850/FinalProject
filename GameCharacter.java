public class GameCharacter {
    private String name;
    private int health;
    private int levels;

    public GameCharacter(String name, int health, int levels) {
        this.name = name;
        this.health = health;
        this.levels = levels;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }

    public int getLevels() { return levels; }
    public void setLevels(int levels) { this.levels = levels; }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Health: " + health);
        System.out.println("Levels: " + levels);
        System.out.println("\n");
    }
}