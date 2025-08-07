package dji.midware.ble;

public class BLEObject implements Comparable {
    private static final String TAG;
    public String address;
    public BLEEvent event;
    public boolean isBonded;
    public boolean isOnGimbal;
    public String name;
    public int rssi;

    @Override
    public int compareTo(Object object0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        return this.address.hashCode();
    }

    @Override
    public String toString() {
    }
}

