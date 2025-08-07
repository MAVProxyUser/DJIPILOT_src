package dji.common.flightcontroller.rtk;

public class NetworkServiceSettings {
    public static final class Builder {
        private String mountPoint;
        private String password;
        private int port;
        private String serverAddress;
        private String userName;

        static String access$000(Builder networkServiceSettings$Builder0) {
        }

        static int access$100(Builder networkServiceSettings$Builder0) {
        }

        static String access$200(Builder networkServiceSettings$Builder0) {
        }

        static String access$300(Builder networkServiceSettings$Builder0) {
        }

        static String access$400(Builder networkServiceSettings$Builder0) {
        }

        public NetworkServiceSettings build() {
        }

        public Builder ip(String s) {
        }

        public Builder mountPoint(String s) {
        }

        public Builder password(String s) {
            this.password = s;
            return this;
        }

        public Builder port(int v) {
        }

        public Builder userName(String s) {
        }
    }

    private String mountPoint;
    private String password;
    private int port;
    private String serverAddress;
    private String userName;

    public NetworkServiceSettings() {
    }

    private NetworkServiceSettings(Builder networkServiceSettings$Builder0) {
    }

    NetworkServiceSettings(Builder networkServiceSettings$Builder0, dji.common.flightcontroller.rtk.NetworkServiceSettings.1 networkServiceSettings$10) {
        this(networkServiceSettings$Builder0);
    }

    public String getMountPoint() {
    }

    public String getPassword() {
    }

    public int getPort() {
        return this.port;
    }

    public String getServerAddress() {
    }

    public String getUserName() {
    }

    public boolean isValid() {
    }

    class dji.common.flightcontroller.rtk.NetworkServiceSettings.1 {
    }

}

