public class Medic extends Hero {
    private float healPoints;

    public Medic(int health, int damage, String superAbilityType, float healPoints) {
        super(health, damage, superAbilityType);
        this.healPoints = healPoints;
    }

    @Override
    public void applySuperAbility() {
        System.out.println("Medic применил суперспособность: " + getSuperPower());
    }

    public void increaseExperience()
    {
        healPoints *= 1.1f;
    }
}
