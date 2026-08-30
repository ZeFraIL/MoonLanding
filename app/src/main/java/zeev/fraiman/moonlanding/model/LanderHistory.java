package zeev.fraiman.moonlanding.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Stores snapshots of the lander state during flight.
 */
public class LanderHistory {
    public static class DataPoint {
        public final double altitude;
        public final double velocity;
        public final boolean isThrusting;

        public DataPoint(double altitude, double velocity, boolean isThrusting) {
            this.altitude = altitude;
            this.velocity = velocity;
            this.isThrusting = isThrusting;
        }
    }

    private final List<DataPoint> points = new ArrayList<>();

    public void add(double altitude, double velocity, boolean isThrusting) {
        points.add(new DataPoint(altitude, velocity, isThrusting));
    }

    public List<DataPoint> getPoints() {
        return points;
    }

    public void clear() {
        points.clear();
    }
}
