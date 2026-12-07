package hunter;

import monster.Monster;

public interface Fighter extends Hunter {
    int attack(Monster target);
}
