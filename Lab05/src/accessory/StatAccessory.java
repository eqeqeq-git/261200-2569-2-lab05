package accessory;

import stats.Stats;

public interface StatAccessory extends Accessory {
    @Override
    Stats statBonus();
}
