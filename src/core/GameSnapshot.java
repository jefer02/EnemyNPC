package core;

public class GameSnapshot {

    private final String enemyName;
    private final String enemyState;
    private final int enemyHealth;
    private final int enemyMaxHealth;
    private final double enemyX;
    private final double enemyY;

    private final String playerName;
    private final int playerHealth;
    private final double playerX;
    private final double playerY;

    private final double distance;
    private final int tick;

    public GameSnapshot(
            String enemyName,
            String enemyState,
            int enemyHealth,
            int enemyMaxHealth,
            double enemyX,
            double enemyY,
            String playerName,
            int playerHealth,
            double playerX,
            double playerY,
            double distance,
            int tick
    ) {
        this.enemyName = enemyName;
        this.enemyState = enemyState;
        this.enemyHealth = enemyHealth;
        this.enemyMaxHealth = enemyMaxHealth;
        this.enemyX = enemyX;
        this.enemyY = enemyY;
        this.playerName = playerName;
        this.playerHealth = playerHealth;
        this.playerX = playerX;
        this.playerY = playerY;
        this.distance = distance;
        this.tick = tick;
    }

    public String getEnemyName() {
        return enemyName;
    }

    public String getEnemyState() {
        return enemyState;
    }

    public int getEnemyHealth() {
        return enemyHealth;
    }

    public int getEnemyMaxHealth() {
        return enemyMaxHealth;
    }

    public double getEnemyX() {
        return enemyX;
    }

    public double getEnemyY() {
        return enemyY;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getPlayerHealth() {
        return playerHealth;
    }

    public double getPlayerX() {
        return playerX;
    }

    public double getPlayerY() {
        return playerY;
    }

    public double getDistance() {
        return distance;
    }

    public int getTick() {
        return tick;
    }
}
