package core;

public class Player {

    private static final int MAX_HEALTH = 100;

    private String name;
    private int health;
    private Position position;
    private boolean alive;

    public Player(String name, double startX, double startY) {
        this.name = name;
        this.health = MAX_HEALTH;
        this.position = new Position(startX, startY);
        this.alive = true;
    }

    /**
     * Player takes damage from the enemy.
     *
     * @param amount Damage points received.
     */
    public void takeDamage(int amount) {
        this.health = Math.max(0, this.health - amount);
        if (this.health == 0) {
            this.alive = false;
            System.out.println("  " + name + " has been defeated!");
        }
    }

    /**
     * Moves the player to a new position (simulates player movement).
     *
     * @param x New X coordinate.
     * @param y New Y coordinate.
     */
    public void moveTo(double x, double y) {
        this.position.setX(x);
        this.position.setY(y);
    }

    public String getName()        { return name; }
    public int getHealth()         { return health; }
    public Position getPosition()  { return position; }
    public boolean isAlive()       { return alive; }
}
