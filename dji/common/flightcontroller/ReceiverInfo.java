package dji.common.flightcontroller;

public final class ReceiverInfo {
    private final boolean constellationSupported;
    private final int satelliteCount;

    private ReceiverInfo(boolean z, int v) {
    }

    public static ReceiverInfo createInstance(boolean z, int v) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            return this.isConstellationSupported() != ((ReceiverInfo)object0).isConstellationSupported() ? false : this.getSatelliteCount() == ((ReceiverInfo)object0).getSatelliteCount();
        }
        return false;
    }

    public int getSatelliteCount() {
        return this.satelliteCount;
    }

    @Override
    public int hashCode() {
        return this.isConstellationSupported() * 0x1F + this.getSatelliteCount();
    }

    public boolean isConstellationSupported() {
    }
}

