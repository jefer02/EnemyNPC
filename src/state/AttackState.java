package state;

import core.EnemyNPC;
import core.Player;

public class AttackState implements EnemyState {

    @Override
    public void update(EnemyNPC enemy, Player player) {
        double distance = enemy.distanceTo(player);

        enemy.performAttack(player);

        if (enemy.getHealth() <= EnemyNPC.FLEE_HEALTH) {
            enemy.setState(new FleeState());
            return;
        }

        if (distance > EnemyNPC.ATTACK_RANGE) {
            enemy.setState(new ChaseState());
        }
    }

    @Override
    public String getStateName() {
        return "ATTACK";
    }
}
