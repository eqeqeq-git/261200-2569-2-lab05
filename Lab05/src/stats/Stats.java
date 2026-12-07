package stats;

/** ค่าสถานะ STR / AGI / VIT / INT (immutable) */
public interface Stats {
    Stats ZERO = new BasicStats(0, 0, 0, 0);

    int strength();      // STR: พลังโจมตีทางกายภาพ (Fighter)
    int agility();       // AGI: ความคล่องตัว / ความเร็วเคลื่อนที่
    int vitality();      // VIT: ความทนทาน (Tank)
    int intelligence();  // INT: พลังเวท (Mage) และปริมาณฟื้นฟู (Healer)

    /** รวมค่าสถานะ คืนออบเจ็กต์ใหม่ ไม่แก้ไขออบเจ็กต์เดิม */
    Stats plus(Stats other);

    static Stats of(int str, int agi, int vit, int intel) {
        return new BasicStats(str, agi, vit, intel);
    }
}
