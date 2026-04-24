package state;

import core.EnemyNPC;
import core.Player;

public class FleeState implements EnemyState {

    @Override
    public void update(EnemyNPC enemy, Player player) {
        double distance = enemy.distanceTo(player);

        enemy.fleeFromPlayer(player);

        if (distance >= EnemyNPC.SAFE_RANGE) {
            enemy.setState(new PatrolState());
        }
    }

    @Override
    public String getStateName() {
        return "FLEE";
    }
}
