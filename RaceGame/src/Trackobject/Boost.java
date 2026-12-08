package TrackObject;

import vehicles.Vehicle;


public class Boost extends TrackObject {
    private final double multiplier;
    private final double duration; 

    public Boost(double x, double y, double radius, double multiplier, double duration) {
        super(x, y, radius);
        this.multiplier = multiplier;
        this.duration = duration;
    }

    public Boost(double x, double y) {
        this(x, y, 1.0, 1.5, 3.0);
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        double boosted = vehicle.getSpeed() * multiplier;
        double cap = vehicle.getMaxSpeed() * multiplier;
        vehicle.setSpeed(Math.min(boosted, cap));
        active = false;
    }

    public double getMultiplier() { return multiplier; }
    public double getDuration() { return duration; }
}