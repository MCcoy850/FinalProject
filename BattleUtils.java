/**
 * Utility class for battle calculations and combat logging.
 * Demonstrates method overloading with multiple signatures.
 */
import java.util.Random;

public class BattleUtils {
    private static Random rand = new Random();

    // Overloaded attack rolls
    public static int rollAttack() {
        return rand.nextInt(6) + 1; // basic 1–6
    }

    public static int rollAttack(int bonus) {
        return rand.nextInt(6) + 1 + bonus;
    }

    public static int rollAttack(String weapon, int bonus) {
        int roll;
        switch (weapon.toLowerCase()) {
            case "sword": roll = rand.nextInt(8) + 1; break;
            case "blaster": roll = rand.nextInt(10) + 1; break;
            case "axe": roll = rand.nextInt(12) + 1; break;
            default: roll = rand.nextInt(6) + 1;
        }
        return roll + bonus;
    }

    // Overloaded combat logs
    public static String formatLog(String event) {
        return "[Event] " + event;
    }

    public static String formatLog(String attacker, int damage) {
        return attacker + " deals " + damage + " damage!";
    }

    public static String formatLog(String attacker, String target, int damage) {
        return attacker + " hits " + target + " for " + damage + " dmg!";
    }
}
