package hunter;

import monster.Monster;
import stats.Stats;

public class BasicFighter extends AbstractHunter implements Fighter {
    public BasicFighter(String name, Stats baseStats, int maxHp) {
        super(name, baseStats, maxHp);
    }

    @Override
    public int attack(Monster target) {
        if (isDown() || !target.isAlive()) return 0;
        int damage = effectiveStats().strength() * 2;
        int before = target.currentHp();
        target.takeDamage(damage);
        return before - target.currentHp(); // ความเสียหายจริง
    }
}
