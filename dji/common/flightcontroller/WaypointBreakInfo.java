package dji.common.flightcontroller;

public class WaypointBreakInfo {
    private float alt;
    private int breakPointIndex;
    private boolean isInfoValide;
    private double latitude;
    private double longitude;
    private long missionId;

    public float getAlt() {
    }

    public int getBreakPointIndex() {
        return this.breakPointIndex;
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public long getMissionId() {
    }

    public boolean isInfoValide() {
    }

    public void setAlt(float f) {
    }

    public void setBreakPointIndex(int v) {
    }

    public void setInfoValide(boolean z) {
        this.isInfoValide = z;
    }

    public void setLatitude(double f) {
        this.latitude = f;
    }

    public void setLongitude(double f) {
        this.longitude = f;
    }

    public void setMissionId(long v) {
        this.missionId = v;
    }

    @Override
    public String toString() {
    }
}

