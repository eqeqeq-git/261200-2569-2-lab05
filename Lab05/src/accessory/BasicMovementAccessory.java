package accessory;

public final class BasicMovementAccessory implements MovementAccessory {
    private final String name;
    private final Slot slot;
    private final double speedBonus;

    public BasicMovementAccessory(String name, Slot slot, double speedBonus) {
        if (speedBonus <= 0) {
            throw new IllegalArgumentException("MovementAccessory ต้องมี moveSpeedBonus > 0");
        }
        this.name = name;
        this.slot = slot;
        this.speedBonus = speedBonus;
    }

    @Override public String name() { return name; }
    @Override public Slot slot() { return slot; }
    @Override public double moveSpeedBonus() { return speedBonus; }
}
