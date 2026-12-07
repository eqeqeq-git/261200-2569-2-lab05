package accessory;

import stats.Stats;

public interface Accessory {
    String name();
    Slot slot();

    default Stats statBonus() {
        return Stats.ZERO;
    }
    default double moveSpeedBonus() {
        return 0.0;
    }
}
