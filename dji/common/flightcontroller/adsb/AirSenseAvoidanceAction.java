package dji.common.flightcontroller.adsb;

public class AirSenseAvoidanceAction {
    public interface Callback {
        void onUpdate(AirSenseAvoidanceAction arg1);
    }

    private final AirSenseAvoidanceMode airSenseAvoidanceMode;
    private final float avoidanceCountDown;

    public AirSenseAvoidanceAction(float f, AirSenseAvoidanceMode airSenseAvoidanceMode0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public AirSenseAvoidanceMode getAirSenseAvoidanceMode() {
        return this.airSenseAvoidanceMode;
    }

    public float getAvoidanceCountDown() {
    }

    @Override
    public int hashCode() {
    }
}

