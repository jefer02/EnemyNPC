package core;

import state.EnemyState;
import state.PatrolState;

public class EnemyNPC {

    public static final double DETECTION_RANGE = 15.0;
    public static final double ATTACK_RANGE = 3.0;
    public static final double SAFE_RANGE = 20.0;
    public static final int FLEE_HEALTH = 30;
    public static final int ATTACK_DAMAGE = 10;
    public static final int ATTACK_COOLDOWN = 2;
    public static final double MOVE_SPEED = 2.0;

    private EnemyState currentState;

    private final String name;
    private int health;
    private final int maxHealth;
    private final Position position;
    private int attackCooldownCounter;

    private final Position[] waypoints;
    private int currentWaypointIndex;

    public EnemyNPC(String name, int maxHealth, double startX, double startY) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.position = new Position(startX, startY);
        this.attackCooldownCounter = 0;

        this.waypoints = new Position[] {
            new Position(startX, startY),
            new Position(startX + 8, startY),
            new Position(startX + 8, startY + 8),
            new Position(startX, startY + 8)
        };
        this.currentWaypointIndex = 0;
        this.currentState = new PatrolState();
    }

    public void update(Player player) {
        currentState.update(this, player);
    }

    public void setState(EnemyState newState) {
        this.currentState = newState;
    }

    public void takeDamage(int amount) {
        health = Math.max(0, health - amount);
    }

    public void performAttack(Player player) {
        if (attackCooldownCounter > 0) {
            attackCooldownCounter--;
            return;
        }
        player.takeDamage(ATTACK_DAMAGE);
        attackCooldownCounter = ATTACK_COOLDOWN;
    }

    public void patrolStep() {
        Position target = waypoints[currentWaypointIndex];
        position.moveTowards(target, MOVE_SPEED);
        if (position.distanceTo(target) < 0.5) {
            currentWaypointIndex = (currentWaypointIndex + 1) % waypoints.length;
        }
    }

    public void chasePlayer(Player player) {
        position.moveTowards(player.getPosition(), MOVE_SPEED);
    }

    public void fleeFromPlayer(Player player) {
        position.moveAwayFrom(player.getPosition(), MOVE_SPEED);
    }

    public double distanceTo(Player player) {
        return position.distanceTo(player.getPosition());
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public Position getPosition() {
        return position;
    }

    public EnemyState getCurrentState() {
        return currentState;
    }

    public boolean isAlive() {
        return health > 0;
    }
}
