package core;

public class Position {

    private double x;
    private double y;

    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Calculates the Euclidean distance between this position and another.
     *
     * @param other The target position.
     * @return Distance as a double.
     */
    public double distanceTo(Position other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Moves this position one step towards a target position.
     *
     * @param target The position to move toward.
     * @param speed  Number of units to move per step.
     */
    public void moveTowards(Position target, double speed) {
        double dist = distanceTo(target);
        if (dist < speed) {
            this.x = target.x;
            this.y = target.y;
            return;
        }
        double ratio = speed / dist;
        this.x += (target.x - this.x) * ratio;
        this.y += (target.y - this.y) * ratio;
    }

    /**
     * Moves this position away from a target position.
     *
     * @param target The position to flee from.
     * @param speed  Number of units to move per step.
     */
    public void moveAwayFrom(Position target, double speed) {
        double dist = distanceTo(target);
        if (dist == 0) {
            this.x += speed;
            return;
        }
        double ratio = speed / dist;
        this.x -= (target.x - this.x) * ratio;
        this.y -= (target.y - this.y) * ratio;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }

}
