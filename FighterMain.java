/**
 * Dice Battle Arena Driver
 * API classes used: ArrayList, Random, Collections, String
 */
import java.util.ArrayList;
import java.util.Collections;

public class FighterMain {
    public static void main(String[] args) {
        // 1. Create fighters
        ArrayList<Fighter> fighters = new ArrayList<>();
        fighters.add(new Fighter("Astra", 30, 3));
        fighters.add(new Fighter("Blaze", 25, 4));
        fighters.add(new Fighter("Nova", 28, 2));
        fighters.add(new Fighter("Orion", 35, 5));
        fighters.add(new Fighter("Lyra", 20, 6));

        System.out.println("=== Starting Fighters ===");
        for (Fighter f : fighters) {
            System.out.println(f);
        }
        System.out.println();

        int round = 1;
        while (fighters.stream().filter(Fighter::isAlive).count() > 1) {
            System.out.println("=== Round " + round + " ===");
            Collections.shuffle(fighters); // randomize turn order

            for (Fighter attacker : fighters) {
                if (!attacker.isAlive()) continue;

                // pick a random target
                Fighter target;
                do {
                    target = fighters.get((int)(Math.random() * fighters.size()));
                } while (!target.isAlive() || target == attacker);

                // demonstrate overloaded attack methods
                int damage;
                if (round % 3 == 1) {
                    damage = BattleUtils.rollAttack();
                } else if (round % 3 == 2) {
                    damage = BattleUtils.rollAttack(attacker.getAttackPower());
                } else {
                    damage = BattleUtils.rollAttack("Sword", attacker.getAttackPower());
                }

                // apply damage
                target.setHp(Math.max(0, target.getHp() - damage));

                // log combat
                System.out.println(BattleUtils.formatLog(attacker.getName(), target.getName(), damage));

                if (!target.isAlive()) {
                    System.out.println(BattleUtils.formatLog(target.getName() + " has been eliminated!"));
                }
            }
            round++;
            System.out.println();
        }

        // Final winner
        Fighter winner = fighters.stream().filter(Fighter::isAlive).findFirst().orElse(null);
        System.out.println("=== Battle Over ===");
        if (winner != null) {
            System.out.println("Winner: " + winner.getName());
        }
    }
}
