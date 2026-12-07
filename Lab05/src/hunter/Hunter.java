package hunter;

import accessory.Accessory;
import stats.Stats;

import java.util.List;

/** Hunter ทั่วไป: ความสามารถที่ Hunter ทุกสายต้องมี */
public interface Hunter {
    String name();

    /** ค่าสถานะพื้นฐาน (ไม่รวม accessories) */
    Stats baseStats();

    int currentHp();

    int maxHp();

    /** ลด HP ตาม amount (amount >= 0); HP ต้องไม่ต่ำกว่า 0 */
    void takeDamage(int amount);

    /**
     * เพิ่ม HP ตาม amount โดยไม่เกิน maxHp()
     * (เมธอดเสริมนอกตารางในโจทย์ เพื่อให้ Healer ฟื้นฟู Hunter ผ่าน interface ได้)
     */
    void restoreHp(int amount);

    /** accessories ที่สวมอยู่ (อ่านอย่างเดียว) */
    List<Accessory> equipped();

    /** สวม accessory คืน true เมื่อสำเร็จ; ถ้าไม่สำเร็จต้องไม่มีสถานะเปลี่ยน */
    boolean equip(Accessory a);

    void unequip(Accessory a);

    default Stats effectiveStats() {
        Stats s = baseStats();
        for (Accessory a : equipped()) {
            s = s.plus(a.statBonus());
        }
        return s;
    }

    default double moveSpeed() {
        double bonus = 0;
        for (Accessory a : equipped()) {
            bonus += a.moveSpeedBonus();
        }
        return effectiveStats().agility() * 0.1 + bonus;
    }
}
