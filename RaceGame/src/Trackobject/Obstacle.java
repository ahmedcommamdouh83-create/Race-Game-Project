package TrackObject;

import vehicles.Vehicle;


public class Obstacle extends TrackObject {
    private final int damage;
    private final double speedPenalty; 
    private final boolean destructible;

    public Obstacle(double x, double y, double radius, int damage,
                    double speedPenalty, boolean destructible) {
        super(x, y, radius);
        this.damage = damage;
        this.speedPenalty = speedPenalty;
        this.destructible = destructible;
    }

    public Obstacle(double x, double y) {
        this(x, y, 1.0, 10, 0.5, true);
    }

    
    public void applyEffect(Vehicle vehicle) {
        vehicle.setHealth(Math.max(0, vehicle.getHealth() - damage));
        vehicle.setSpeed(vehicle.getSpeed() * speedPenalty);
        if (destructible) {
            active = false;
        }
    }

    public int getDamage() { return damage; }
}