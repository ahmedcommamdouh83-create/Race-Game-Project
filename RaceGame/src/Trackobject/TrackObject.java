package TrackObject;

import vehicles.Vehicle;

public abstract class TrackObject {
    protected double x;
    protected double y;
    protected double radius;
    protected boolean active = true;

    public TrackObject(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    /** Circle-based collision check. */
    public boolean collidesWith(Vehicle vehicle) {
        if (!active) return false;
        double dx = x - vehicle.getX();
        double dy = y - vehicle.getY();
        return Math.hypot(dx, dy) <= radius;
    }

    /** Called every frame. Override for time-based behavior. */
    public void update(double dt) { }

    /** What happens to the vehicle when it hits this object. */
    public abstract void applyEffect(Vehicle vehicle);

    public double getX() { return x; }
    public double getY() { return y; }
    public double getRadius() { return radius; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(x=" + x + ", y=" + y + ", active=" + active + ")";
    }
}