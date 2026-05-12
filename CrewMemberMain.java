public class CrewMemberMain {
    public static void main(String[] args) {
        CrewMember[] crew = {
            new Pilot("Astra", 100, 300),
            new Gunner("Blaze", 90, "Laser Cannon", 5),
            new Engineer("Nova", 80, 10)
        };

        for (CrewMember member : crew) {
            member.describeRole();
            member.useAbility();
            member.recharge();

            if (member instanceof Boostable) {
                ((Boostable) member).activateBoost();
            }
            if (member instanceof Repairable) {
                ((Repairable) member).repairShip(20);
            }
            System.out.println();
        }
    }
}
