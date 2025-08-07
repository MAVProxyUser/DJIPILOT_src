package dji.sdk.flighthub.model;

public final class BoundDevice {
    private String deviceName;
    private String deviceType;
    private String sn;

    public String getModel() {
    }

    public String getName() {
    }

    public String getSn() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Override
    public String toString() {
        return "BoundDevice{name=\'" + this.deviceName + '\'' + ", model=\'" + this.deviceType + '\'' + ", sn=\'" + this.sn + '\'' + '}';
    }
}

