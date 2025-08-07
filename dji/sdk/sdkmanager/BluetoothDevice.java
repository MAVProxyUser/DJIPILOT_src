package dji.sdk.sdkmanager;

public class BluetoothDevice {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BluetoothDeviceStatus extends Enum {
        private static final BluetoothDeviceStatus[] $VALUES;
        public static final enum BluetoothDeviceStatus CONNECTED;
        public static final enum BluetoothDeviceStatus CONNECTING;
        public static final enum BluetoothDeviceStatus DISCONNECTED;

        static {
        }

        private BluetoothDeviceStatus(String s, int v) {
        }

        public static BluetoothDeviceStatus valueOf(String s) {
            return (BluetoothDeviceStatus)Enum.valueOf(BluetoothDeviceStatus.class, s);
        }

        public static BluetoothDeviceStatus[] values() {
        }
    }

    private static final String TAG;
    private String address;
    private String name;
    private int rssi;
    private BluetoothDeviceStatus status;

    @Override
    public boolean equals(Object object0) {
        boolean z = super.equals(object0);
        return (z) || !(object0 instanceof BluetoothDevice) ? z : ((BluetoothDevice)object0).address.equals(this.address);
    }

    public String getAddress() {
    }

    public String getName() {
        return this.name;
    }

    public int getRssi() {
    }

    public BluetoothDeviceStatus getStatus() {
    }

    @Override
    public int hashCode() {
    }

    public void setAddress(String s) {
    }

    public void setName(String s) {
    }

    public void setRssi(int v) {
    }

    public void setStatus(BluetoothDeviceStatus bluetoothDevice$BluetoothDeviceStatus0) {
    }

    @Override
    public String toString() {
        return this.name;
    }
}

