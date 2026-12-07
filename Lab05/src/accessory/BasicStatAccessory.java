package accessory;

import stats.Stats;

public final class BasicStatAccessory implements StatAccessory {
    private final String name;
    private final Slot slot;
    private final Stats bonus;

    public BasicStatAccessory(String name, Slot slot, Stats bonus) {
        if (bonus.strength() == 0 && bonus.agility() == 0
                && bonus.vitality() == 0 && bonus.intelligence() == 0) {
            throw new IllegalArgumentException("StatAccessory ต้องเพิ่มค่าสถานะอย่างน้อยหนึ่งค่า");
        }
        this.name = name;
        this.slot = slot;
        this.bonus = bonus;
    }

    @Override public String name() { return name; }
    @Override public Slot slot() { return slot; }
    @Override public Stats statBonus() { return bonus; }
}
