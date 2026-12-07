package hunter;

import monster.Monster;

public interface Mage extends Hunter {
    int currentMp();
    boolean castBlast(Monster target);
}
