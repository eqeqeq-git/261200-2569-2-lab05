package accessory;

import monster.Element;

import java.util.EnumMap;
import java.util.Map;

public final class BasicResistAccessory implements ResistAccessory {
    private final String name;
    private final Slot slot;
    private final Map<Element, Double> resist = new EnumMap<>(Element.class);

    public BasicResistAccessory(String name, Slot slot, Map<Element, Double> resist) {
        for (double v : resist.values()) {
            if (v < 0.0 || v > 1.0) {
                throw new IllegalArgumentException("resistance ต้องอยู่ระหว่าง 0.0 ถึง 1.0");
            }
        }
        this.name = name;
        this.slot = slot;
        this.resist.putAll(resist);
    }

    @Override public String name() { return name; }
    @Override public Slot slot() { return slot; }
    @Override public double resistance(Element e) { return resist.getOrDefault(e, 0.0); }
}
