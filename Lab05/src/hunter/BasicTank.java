package hunter;

import stats.Stats;

public class BasicTank extends AbstractHunter implements Tank {
    private boolean guarding;

    public BasicTank(String name, Stats baseStats, int maxHp) {
        super(name, baseStats, maxHp);
    }

    @Override
    public void guard() {
        if (!isDown()) guarding = true;
    }

    public double guardReduction() {
        return Math.min(0.75, 0.2 + 0.01 * effectiveStats().vitality());
    }

    @Override
    public void takeDamage(int amount) {
        if (amount < 0) throw new IllegalArgumentException("amount ต้องไม่ติดลบ");
        if (guarding) {
            amount = (int) Math.round(amount * (1.0 - guardReduction()));
            guarding = false;
        }
        super.takeDamage(amount);
    }
}
