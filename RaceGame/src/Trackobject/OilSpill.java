package TrackObject;

import java.util.HashSet;
import java.util.Set;

import vehicles.Vehicle;


public class OilSpill extends TrackObject {
    private final double tractionFactor; 
    private final double duration;       
    private final Set<Vehicle> affected = new HashSet<>();

    public OilSpill(double x, double y, double radius, double tractionFactor, double duration) {
        super(x, y, radius);
        this.tractionFactor = tractionFactor;
        this.duration = duration;
    }

    public OilSpill(double x, double y) {
        this(x, y, 2.0, 0.3, 2.0);
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        if (!affected.add(vehicle)) return; 
        vehicle.setTraction(tractionFactor);
    }

    @Override
    public void update(double dt) {
        affected.clear(); // allow re-applying next frame if still touching
    }

    public double getTractionFactor() { return tractionFactor; }
    public double getDuration() { return duration; }
}