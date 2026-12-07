package hunter;

import stats.Stats;

public class BasicHealer extends AbstractHunter implements Healer {
    public BasicHealer(String name, Stats baseStats, int maxHp) {
        super(name, baseStats, maxHp);
    }

    @Override
    public void heal(Hunter target, int amount) {
        if (amount < 0) throw new IllegalArgumentException("amount ต้องไม่ติดลบ");
        if (isDown() || target.currentHp() == 0) return;
        int boosted = amount * (100 + effectiveStats().intelligence()) / 100;
        target.restoreHp(boosted);
    }
}
