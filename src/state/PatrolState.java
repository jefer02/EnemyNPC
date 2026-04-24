package state;

import core.EnemyNPC;
import core.Player;

public class PatrolState implements EnemyState {

    @Override
    public void update(EnemyNPC enemy, Player player) {
        double distance = enemy.distanceTo(player);

        enemy.patrolStep();

        if (distance <= EnemyNPC.DETECTION_RANGE) {
            enemy.setState(new ChaseState());
        }
    }

    @Override
    public String getStateName() {
        return "PATROL";
    }
}
