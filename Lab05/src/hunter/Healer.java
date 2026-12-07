package hunter;

public interface Healer extends Hunter {
    void heal(Hunter target, int amount);
}
