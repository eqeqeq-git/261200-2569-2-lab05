package hunter;

import monster.Monster;
import stats.Stats;

public class BasicMage extends AbstractHunter implements Mage {
    public static final int BLAST_COST = 10;
    private int currentMp;

    public BasicMage(String name, Stats baseStats, int maxHp, int mp) {
        super(name, baseStats, maxHp);
        this.currentMp = mp;
    }

    @Override public int currentMp() { return currentMp; }

    @Override
    public boolean castBlast(Monster target) {
        if (isDown() || !target.isAlive() || currentMp < BLAST_COST) return false;
        currentMp -= BLAST_COST;
        target.takeDamage(effectiveStats().intelligence() * 3);
        return true;
    }
}
