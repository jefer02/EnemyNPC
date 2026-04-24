package state;

import core.EnemyNPC;
import core.Player;

public class ChaseState implements EnemyState {

    @Override
    public void update(EnemyNPC enemy, Player player) {
        double distance = enemy.distanceTo(player);

        enemy.chasePlayer(player);

        if (distance <= EnemyNPC.ATTACK_RANGE) {
            enemy.setState(new AttackState());
            return;
        }

        if (distance > EnemyNPC.DETECTION_RANGE) {
            enemy.setState(new PatrolState());
        }
    }

    @Override
    public String getStateName() {
        return "CHASE";
    }
}
