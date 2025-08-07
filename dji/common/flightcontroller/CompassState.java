package dji.common.flightcontroller;

public class CompassState {
    public interface Callback {
        void onUpdate(CompassState arg1);
    }

    private int index;
    private CompassSensorState sensorState;
    private int sensorValue;
    private CompassState[] subCompassStates;

    public CompassState(int v) {
        this.index = -1;
        if(v > 0) {
            this.subCompassStates = new CompassState[v];
            for(int v1 = 0; v1 < v; ++v1) {
                CompassState compassState0 = new CompassState(0);
                compassState0.setIndex(v1);
                this.subCompassStates[v1] = compassState0;
            }
        }
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getIndex() {
    }

    public CompassSensorState getSensorState() {
    }

    public int getSensorValue() {
    }

    public CompassState[] getSubCompassStates() {
    }

    @Override
    public int hashCode() {
    }

    public void setIndex(int v) {
    }

    public void setSensorState(CompassSensorState compassSensorState0) {
        this.sensorState = compassSensorState0;
    }

    public void setSensorValue(int v) {
    }

    @Override
    public String toString() {
    }
}

