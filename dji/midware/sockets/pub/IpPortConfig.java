package dji.midware.sockets.pub;

public class IpPortConfig {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ConnectType extends Enum {
        public static final enum ConnectType DRONE;
        public static final enum ConnectType RC;
        public static final enum ConnectType UNKNOWN;
        private static final ConnectType[] liW;
        int value;

        static {
        }

        private ConnectType(String s, int v, int v1) {
        }

        public static ConnectType valueOf(String s) {
        }

        public static ConnectType[] values() {
            return (ConnectType[])ConnectType.liW.clone();
        }
    }

    public String ip;
    public ConnectType liV;
    public int port;

    public IpPortConfig(String s, int v, ConnectType ipPortConfig$ConnectType0) {
    }

    public boolean dGS() {
    }

    public boolean dGT() {
    }
}

