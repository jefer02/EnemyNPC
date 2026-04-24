package web;

import core.EnemyNPC;
import core.GameSnapshot;
import core.Player;

import java.util.HashMap;
import java.util.Map;

public class GameController {

    private EnemyNPC enemy;
    private Player player;
    private int tick;

    public GameController() {
        reset();
    }

    public synchronized GameSnapshot getSnapshot() {
        return new GameSnapshot(
                enemy.getName(),
                enemy.getCurrentState().getStateName(),
                enemy.getHealth(),
                enemy.getMaxHealth(),
                enemy.getPosition().getX(),
                enemy.getPosition().getY(),
                player.getName(),
                player.getHealth(),
                player.getPosition().getX(),
                player.getPosition().getY(),
                enemy.distanceTo(player),
                tick
        );
    }

    public synchronized GameSnapshot executeAction(String action) {
        Map<String, Runnable> actions = new HashMap<>();
        actions.put("tick", this::runTick);
        actions.put("detectPlayer", this::detectPlayer);
        actions.put("moveCloser", this::moveCloser);
        actions.put("attack", this::forceAttackScenario);
        actions.put("receiveDamage", this::applyDamageToEnemy);
        actions.put("escape", this::escapeWithPlayer);
        actions.put("reset", this::reset);

        Runnable command = actions.get(action);
        if (command != null) {
            command.run();
        }

        return getSnapshot();
    }

    private void runTick() {
        enemy.update(player);
        tick++;
    }

    private void detectPlayer() {
        player.moveTo(10.0, 0.0);
        runTick();
    }

    private void moveCloser() {
        player.moveTo(2.0, 0.0);
        runTick();
    }

    private void forceAttackScenario() {
        player.moveTo(1.0, 0.0);
        runTick();
    }

    private void applyDamageToEnemy() {
        enemy.takeDamage(20);
        runTick();
    }

    private void escapeWithPlayer() {
        player.moveTo(60.0, 60.0);
        runTick();
    }

    private void reset() {
        enemy = new EnemyNPC("Goblin Scout", 100, 0, 0);
        player = new Player("Hero", 50, 50);
        tick = 0;
    }
}
