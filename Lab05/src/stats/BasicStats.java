package stats;

/** implementation ของ Stats แบบ immutable (record) */
public record BasicStats(int strength, int agility, int vitality, int intelligence) implements Stats {

    @Override
    public Stats plus(Stats other) {
        return new BasicStats(
                strength + other.strength(),
                agility + other.agility(),
                vitality + other.vitality(),
                intelligence + other.intelligence());
    }

    @Override
    public String toString() {
        return "STR " + strength + " / AGI " + agility + " / VIT " + vitality + " / INT " + intelligence;
    }
}
