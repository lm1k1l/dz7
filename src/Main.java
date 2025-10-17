public class Main {
    public static void main(String[] args) {
        Hero[] heroes = {
                new Warrior(300, 50, "CRITICAL DAMAGE"),
                new Magic(250, 70, "FIRE BLAST"),
                new Medic(200, 20, "HEAL ALLIES", 100)
        };

        for (Hero hero : heroes) {
            hero.applySuperAbility();

            if (hero instanceof Medic medic) {
                medic.increaseExperience();
            }
        }
    }
}