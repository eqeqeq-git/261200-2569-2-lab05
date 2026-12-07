package monster;

import accessory.Accessory;
import accessory.ResistAccessory;
import hunter.Hunter;

public class Monster {
    private final String name;
    private final int maxHp;
    private final Element element;
    private final int attackPower;
    private int currentHp;

    public Monster(String name, int maxHp, Element element, int attackPower) {
        if (maxHp <= 0) throw new IllegalArgumentException("maxHp ต้องมากกว่า 0");
        this.name = name;
        this.maxHp = maxHp;
        this.element = element;
        this.attackPower = attackPower;
        this.currentHp = maxHp;
    }

    public String name() { return name; }
    public int maxHp() { return maxHp; }
    public Element element() { return element; }
    public int currentHp() { return currentHp; }
    public boolean isAlive() { return currentHp > 0; }

    public void takeDamage(int amount) {
        if (amount < 0) throw new IllegalArgumentException("amount ต้องไม่ติดลบ");
        currentHp = Math.max(0, currentHp - amount);
    }

    public void attack(Hunter target) {
        if (!isAlive()) return;
        double resist = 0.0;
        for (Accessory a : target.equipped()) {
            if (a instanceof ResistAccessory r) {
                resist = Math.max(resist, r.resistance(element));
            }
        }
        target.takeDamage((int) Math.round(attackPower * (1.0 - resist)));
    }
}
