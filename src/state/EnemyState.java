package state;

import core.EnemyNPC;
import core.Player;

public interface EnemyState {

    void update(EnemyNPC enemy, Player player);

    String getStateName();
}
