

public class main {
    public static void main(String[] args) {
        GameCharacter hero = new GameCharacter("Arthur", 100, 5);
        hero.displayInfo();
        hero.setHealth(80);
            System.out.print(hero.getName() + " now has " + hero.getHealth() + " health.");

        System.out.println("\n\n");


        GameCharacter Villain = new GameCharacter("Demon KIng", 200, 10);
        Villain.displayInfo();
        Villain.setHealth(1000);
            System.out.println(Villain.getName() + " now has " + Villain.getHealth() + " health.");
    }
}